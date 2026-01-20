package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/submit")
    public ResponseEntity<?> submit(@AuthenticationPrincipal UserDetails user,
                                    @RequestBody AttendanceRequestDTO request) {
        attendanceService.submitAttendance(user.getUsername(), request);
        return GlobalResponseHandler.buildSuccessResponse("Anda telah berhasil absen", HttpStatus.OK);
    }

    @GetMapping("{classSessionId}")
    public ResponseEntity<?> getUserAttendance(@PathVariable Long classSessionId) {
        return GlobalResponseHandler.buildSuccessResponse(attendanceService.getUserAttendance(classSessionId), HttpStatus.OK);
    }

    @GetMapping("/download-excel/{classSessionId}")
    public ResponseEntity<?> downloadExcel(@PathVariable("classSessionId") Long classSessionId) {
        String filename = "laporan_absensi.xlsx";
        InputStreamResource file = new InputStreamResource(attendanceService.loadExcel(classSessionId));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(file);
    }
}
