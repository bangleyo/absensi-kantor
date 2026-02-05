package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.AttendanceHistoryResponseDTO;
import com.auratrack.engine.attendancesystem.dto.response.ErrorResponseDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.helper.UserSessionComponentHelper;
import com.auratrack.engine.attendancesystem.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final UserSessionComponentHelper userSessionComponentHelper;

//    @PostMapping("/submit")
//    public ResponseEntity<?> submit(@AuthenticationPrincipal UserDetails user,
//                                    @RequestBody AttendanceRequestDTO request) {
//        attendanceService.submitAttendance(user.getUsername(), request);
//        return GlobalResponseHandler.buildSuccessResponse("Anda telah berhasil absen", HttpStatus.OK);
//    }
//
//    @GetMapping("{classSessionId}")
//    public ResponseEntity<?> getUserAttendance(@PathVariable Long classSessionId) {
//        return GlobalResponseHandler.buildSuccessResponse(attendanceService.getUserAttendance(classSessionId), HttpStatus.OK);
//    }
//
@GetMapping("/export")
public ResponseEntity<?> downloadExcel(
        @RequestParam(required = false) String employeeCode,
        @RequestParam(required = false, defaultValue = "DAILY") String filterType,
        @RequestParam(required = false) String date,
        @RequestParam(required = false) Integer month,
        @RequestParam(required = false) Integer year
) {
    String filename = "laporan_absensi.xlsx";
    String targetEmployeeCode = "";

    // LOGIC PENENTUAN TARGET:
    // 1. Jika param employeeCode ada isinya (spesifik), pakai itu.
    // 2. Jika param employeeCode KOSONG ("") atau NULL:
    //    - Cek Role user (ideally). Tapi karena kita mengandalkan logic service:
    //    - Jika Anda ingin Admin bisa download "ALL", biarkan "" masuk ke service.
    //    - Di sini saya asumsikan User Session Helper aman.

    if (employeeCode != null) {
        targetEmployeeCode = employeeCode;
    }

    InputStreamResource file = new InputStreamResource(attendanceService.loadExcel(targetEmployeeCode, filterType, date, month, year));

    return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
            .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
            .body(file);
}

    @PostMapping("/clock-in")
    public ResponseEntity<?> clockIn(@RequestBody AttendanceRequestDTO request) {
        try {
            String employeeCode = userSessionComponentHelper.getCurrentEmployeeCode();

            // Memanggil service
            String resultService = attendanceService.clockIn(employeeCode, request);

            // Return Success menggunakan Helper
            return GlobalResponseHandler.buildSuccessResponse(
                    resultService,
                    HttpStatus.OK
            );

        } catch (RuntimeException e) {
            // Return Error menggunakan Helper
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("CLOCK_IN_FAILED", e.getMessage()),
                    HttpStatus.BAD_REQUEST
            );
        } catch (Exception e) {
            // Menangkap error umum lain
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("INTERNAL_SERVER_ERROR", "Terjadi kesalahan pada server"),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    // --- CLOCK OUT ---
    @PostMapping("/clock-out")
    public ResponseEntity<?> clockOut(@RequestBody AttendanceRequestDTO request) {
        try {
            String employeeCode = userSessionComponentHelper.getCurrentEmployeeCode();

            String resultService = attendanceService.clockOut(employeeCode, request);

            return GlobalResponseHandler.buildSuccessResponse(
                    resultService,
                    HttpStatus.OK
            );

        } catch (RuntimeException e) {
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("CLOCK_OUT_FAILED", e.getMessage()),
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    // --- GET HISTORY / TODAY ATTENDANCE ---
    @GetMapping
    public ResponseEntity<?> getAttendanceHistory(
            @RequestParam(required = false) String employeeCode, // Param dari URL (opsional)
            @RequestParam(required = false, defaultValue = "DAILY") String filterType,
            @RequestParam(required = false) String date,
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year
    ) {
        try {
            String currentUserCode = userSessionComponentHelper.getCurrentEmployeeCode();
            String targetEmployeeCode;

            if (employeeCode != null) {
                targetEmployeeCode = employeeCode;
            } else {
                targetEmployeeCode = currentUserCode;
            }

            List<AttendanceHistoryResponseDTO> history = attendanceService.getAttendanceHistory(targetEmployeeCode, filterType, date, month, year);

            return GlobalResponseHandler.buildSuccessResponse(
                    history,
                    HttpStatus.OK
            );

        } catch (Exception e) {
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("FETCH_HISTORY_FAILED", e.getMessage()),
                    HttpStatus.BAD_REQUEST
            );
        }
    }
}
