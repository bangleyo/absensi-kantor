package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.AttendanceDetailDTO;
import com.auratrack.engine.attendancesystem.dto.StudentDTO;
import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.AttendanceDetailResponseDTO;
import com.auratrack.engine.attendancesystem.entity.Attendance;
import com.auratrack.engine.attendancesystem.entity.ClassSession;
import com.auratrack.engine.attendancesystem.entity.Student;
import com.auratrack.engine.attendancesystem.helper.ExcelHelper;
import com.auratrack.engine.attendancesystem.helper.TimeHelper;
import com.auratrack.engine.attendancesystem.repository.AttendanceRepository;
import com.auratrack.engine.attendancesystem.repository.ClassSessionRepository;
import com.auratrack.engine.attendancesystem.repository.StudentRepository;
import com.auratrack.engine.attendancesystem.service.AttendanceService;
import com.auratrack.engine.attendancesystem.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final ClassSessionRepository classSessionRepository;
    private final StudentRepository studentRepository;
    private final StudentService studentService;

    private static final double MAX_DISTANCE_METERS = 50.0;

    @Override
    public void submitAttendance(String username, AttendanceRequestDTO request) {
        ClassSession session = classSessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (session.getQrToken() != null &&
                !session.getQrToken().equals(request.getQrToken())) {
            throw new RuntimeException("Invalid QR token");
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(session.getStartTime()) || now.isAfter(session.getEndTime())) {
            throw new RuntimeException("Out of allowed time");
        }

        double distance = distanceMeters(
                session.getLatitude(), session.getLongitude(),
                request.getLatitude(), request.getLongitude()
        );

        boolean valid = distance <= MAX_DISTANCE_METERS;

        Student student = studentRepository
                .findByUserUsernameAndIsActiveTrue(username)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        attendanceRepository.findByClassSessionIdAndStudentNim(
                session.getId(), student.getNim()
        ).ifPresent(a -> { throw new RuntimeException("Already submitted"); });

        Attendance att = new Attendance();
        att.setClassSession(session);
        att.setStudent(student);
        att.setTimestamp(now);
        att.setLatitude(request.getLatitude());
        att.setLongitude(request.getLongitude());
        att.setValid(valid);
        attendanceRepository.save(att);
    }

    @Override
    public List<AttendanceDetailResponseDTO> getUserAttendance(Long classSessionId) {
        List<AttendanceDetailDTO> attendances = attendanceRepository.findAttendanceDetailsBySessionId(classSessionId);
        return attendances.stream().map(
                data -> new AttendanceDetailResponseDTO(
                        data.attendanceId(),
                        TimeHelper.formatAttendanceTimestamp(data.timestamp()),
                        data.valid() ? "Valid" : "Diluar Jangkauan",
                        data.studentNim(),
                        data.studentName())).toList();
    }

    private double distanceMeters(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371000; // meters
        double dLat = Math.toRadians(lat2-lat1);
        double dLon = Math.toRadians(lon2-lon1);
        double a = Math.sin(dLat/2)*Math.sin(dLat/2) +
                Math.cos(Math.toRadians(lat1))*Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon/2)*Math.sin(dLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return R * c;
    }

    public ByteArrayInputStream loadExcel(Long classSessionId) {
        List<Attendance> attendances = attendanceRepository.findByClassSessionId(classSessionId);
        return ExcelHelper.attendanceToExcel(attendances);
    }
}
