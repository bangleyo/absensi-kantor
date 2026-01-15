package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.entity.Attendance;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
        Attendance att = attendanceService.submitAttendance(user.getUsername(), request);
        return GlobalResponseHandler.buildSuccessResponse("Anda telah berhasil absen", HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> test() {
        return GlobalResponseHandler.buildSuccessResponse("Test Okay", HttpStatus.OK);
    }
}
