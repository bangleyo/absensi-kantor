package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.AttendanceHistoryResponseDTO;
import com.auratrack.engine.attendancesystem.entity.DailyAttendance;
import com.auratrack.engine.attendancesystem.entity.Employee;
import com.auratrack.engine.attendancesystem.entity.QrToken;
import com.auratrack.engine.attendancesystem.helper.ExcelHelper;
import com.auratrack.engine.attendancesystem.repository.DailyAttendanceRepository;
import com.auratrack.engine.attendancesystem.repository.EmployeeRepository;
import com.auratrack.engine.attendancesystem.repository.QrTokenRepository;
import com.auratrack.engine.attendancesystem.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {
    private final DailyAttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final QrTokenRepository qrTokenRepository;

    // Koordinat Kantor (Hardcode contoh: Monas Jakarta)
    private static final double OFFICE_LAT = -6.2915;
    private static final double OFFICE_LON = 106.7052;
    private static final double MAX_DISTANCE_METERS = 50.0;

    @Override
    @Transactional(readOnly = true)
    public ByteArrayInputStream loadExcel(String employeeCode, String filterType, String dateStr, Integer month, Integer year) {
        LocalDate startDate;
        LocalDate endDate;
        LocalDate now = LocalDate.now();

        // Default Filter: Harian (Hari ini) jika parameter kosong
        if (filterType == null) filterType = "DAILY";

        switch (filterType.toUpperCase()) {
            case "DAILY":
                // Jika dateStr ada pakai itu, jika tidak pakai hari ini
                LocalDate selectedDate = (dateStr != null) ? LocalDate.parse(dateStr) : now;
                startDate = selectedDate;
                endDate = selectedDate;
                break;

            case "MONTHLY":
                // Jika month/year null, pakai bulan/tahun ini
                int selectedMonth = (month != null) ? month : now.getMonthValue();
                int selectedYearMonth = (year != null) ? year : now.getYear();

                startDate = LocalDate.of(selectedYearMonth, selectedMonth, 1);
                endDate = startDate.withDayOfMonth(startDate.lengthOfMonth()); // Tanggal terakhir bulan tersebut
                break;

            case "YEARLY":
                int selectedYear = (year != null) ? year : now.getYear();
                startDate = LocalDate.of(selectedYear, 1, 1);
                endDate = LocalDate.of(selectedYear, 12, 31);
                break;

            default:
                throw new RuntimeException("Tipe filter tidak valid. Gunakan: DAILY, MONTHLY, atau YEARLY.");
        }

        List<DailyAttendance> rawData;

        // Jika employeeCode diisi, cari spesifik karyawan. Jika null/empty, cari semua (HR View)
        if (employeeCode != null && !employeeCode.isEmpty()) {
            rawData = attendanceRepository.findAllByEmployee_EmployeeCodeAndAttendanceDateBetween(employeeCode, startDate, endDate);
        } else {
            rawData = attendanceRepository.findAllByAttendanceDateBetween(startDate, endDate);
        }
        return ExcelHelper.attendanceToExcel(rawData);
    }

    @Transactional
    public String clockIn(String employeeCode, AttendanceRequestDTO request) {

        // 1. Validasi Employee
        Employee employee = employeeRepository.findByEmployeeCode(employeeCode)
                .orElseThrow(() -> new RuntimeException("Karyawan tidak ditemukan"));

        // 2. Cek apakah sudah absen masuk hari ini?
        if (attendanceRepository.findByEmployeeAndAttendanceDate(employee, LocalDate.now()).isPresent()) {
            throw new RuntimeException("Anda sudah melakukan absen masuk hari ini.");
        }

        // 3. Validasi QR Token
        validateQrToken(request.getQrToken());

        // 4. Validasi Jarak (Geofencing)
        validateLocation(request.getLatitude(), request.getLongitude());

        // 5. Simpan Data Absen
        DailyAttendance attendance = DailyAttendance.builder()
                .employee(employee)
                .attendanceDate(LocalDate.now())
                .clockInTime(LocalDateTime.now())
                .clockInLatitude(request.getLatitude())
                .clockInLongitude(request.getLongitude())
                .clockInQrToken(request.getQrToken())
                .build();

        attendanceRepository.save(attendance);
        return "Berhasil Absen Masuk pada " + LocalDateTime.now();
    }

    @Transactional
    public String clockOut(String employeeCode, AttendanceRequestDTO request) {
        // 1. Validasi Employee
        Employee employee = employeeRepository.findByEmployeeCode(employeeCode)
                .orElseThrow(() -> new RuntimeException("Karyawan tidak ditemukan"));

        // 2. Cari data absen masuk hari ini
        DailyAttendance attendance = attendanceRepository.findByEmployeeAndAttendanceDate(employee, LocalDate.now())
                .orElseThrow(() -> new RuntimeException("Anda belum melakukan absen masuk hari ini."));

        if (attendance.getClockOutTime() != null) {
            throw new RuntimeException("Anda sudah melakukan absen pulang sebelumnya.");
        }

        // 3. Validasi QR & Lokasi
        validateQrToken(request.getQrToken());
        validateLocation(request.getLatitude(), request.getLongitude());

        // 4. Update Data Absen Pulang
        attendance.setClockOutTime(LocalDateTime.now());
        attendance.setClockOutLatitude(request.getLatitude());
        attendance.setClockOutLongitude(request.getLongitude());
        attendance.setClockOutQrToken(request.getQrToken());

        attendanceRepository.save(attendance);
        return "Berhasil Absen Pulang pada " + LocalDateTime.now();
    }

    // --- Helper Methods ---

    private void validateQrToken(String tokenCode) {
        QrToken qrToken = qrTokenRepository.findByTokenCode(tokenCode)
                .orElseThrow(() -> new RuntimeException("QR Code tidak valid / tidak ditemukan di sistem"));

        if (qrToken.getValidUntil().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("QR Code sudah kadaluwarsa (Expired). Silakan scan ulang.");
        }
    }

    private void validateLocation(double lat, double lon) {
        double distance = calculateHaversineDistance(lat, lon, OFFICE_LAT, OFFICE_LON);
        if (distance > MAX_DISTANCE_METERS) {
            throw new RuntimeException("Lokasi tidak valid. Anda berada " + String.format("%.2f", distance) +
                    "m dari kantor. (Maks: " + MAX_DISTANCE_METERS + "m)");
        }
    }

    // Rumus Haversine (Menghitung jarak antar 2 titik koordinat dalam Meter)
    private double calculateHaversineDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Radius Bumi dalam KM

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distanceInKm = R * c;

        return distanceInKm * 1000; // Konversi ke Meter
    }

    public List<AttendanceHistoryResponseDTO> getAttendanceHistory(String employeeCode, String filterType, String dateStr, Integer month, Integer year) {
        LocalDate startDate;
        LocalDate endDate;
        LocalDate now = LocalDate.now();

        // Default Filter: Harian (Hari ini) jika parameter kosong
        if (filterType == null) filterType = "DAILY";

        switch (filterType.toUpperCase()) {
            case "DAILY":
                // Jika dateStr ada pakai itu, jika tidak pakai hari ini
                LocalDate selectedDate = (dateStr != null) ? LocalDate.parse(dateStr) : now;
                startDate = selectedDate;
                endDate = selectedDate;
                break;

            case "MONTHLY":
                // Jika month/year null, pakai bulan/tahun ini
                int selectedMonth = (month != null) ? month : now.getMonthValue();
                int selectedYearMonth = (year != null) ? year : now.getYear();

                startDate = LocalDate.of(selectedYearMonth, selectedMonth, 1);
                endDate = startDate.withDayOfMonth(startDate.lengthOfMonth()); // Tanggal terakhir bulan tersebut
                break;

            case "YEARLY":
                int selectedYear = (year != null) ? year : now.getYear();
                startDate = LocalDate.of(selectedYear, 1, 1);
                endDate = LocalDate.of(selectedYear, 12, 31);
                break;

            default:
                throw new RuntimeException("Tipe filter tidak valid. Gunakan: DAILY, MONTHLY, atau YEARLY.");
        }

        List<DailyAttendance> rawData;

        // Jika employeeCode diisi, cari spesifik karyawan. Jika null/empty, cari semua (HR View)
        if (employeeCode != null && !employeeCode.isEmpty()) {
            rawData = attendanceRepository.findAllByEmployee_EmployeeCodeAndAttendanceDateBetween(employeeCode, startDate, endDate);
        } else {
            rawData = attendanceRepository.findAllByAttendanceDateBetween(startDate, endDate);
        }

        return rawData.stream().map(attendance -> AttendanceHistoryResponseDTO.builder()
                .id(attendance.getId())
                .employeeCode(attendance.getEmployee().getEmployeeCode())
                .employeeName(attendance.getEmployee().getFullName())
                .department(attendance.getEmployee().getDepartment())
                .date(attendance.getAttendanceDate())
                .clockInTime(attendance.getClockInTime())
                .clockOutTime(attendance.getClockOutTime())
                .notes(attendance.getNotes())

                // Tambahkan mapping koordinat disini
                .clockInLatitude(attendance.getClockInLatitude())
                .clockInLongitude(attendance.getClockInLongitude())
                .clockOutLatitude(attendance.getClockOutLatitude())
                .clockOutLongitude(attendance.getClockOutLongitude())

                .build()).toList();
    }
}
