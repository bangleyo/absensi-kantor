package com.auratrack.engine.attendancesystem.dto.response;

public record AttendanceDetailResponseDTO (
    Long id,
    String timestamp,
    String valid,
    String nim,
    String name
){}
