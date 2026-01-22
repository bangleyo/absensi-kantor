package com.auratrack.engine.attendancesystem.dto;

import java.time.LocalDateTime;

public record AttendanceDetailDTO(
        Long attendanceId,
        LocalDateTime timestamp,
        Boolean valid,
        String studentNim,
        String studentName
) {}