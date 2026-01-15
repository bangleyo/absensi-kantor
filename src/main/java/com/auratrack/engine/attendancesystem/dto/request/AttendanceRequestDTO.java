package com.auratrack.engine.attendancesystem.dto.request;

import lombok.Data;

@Data
public class AttendanceRequestDTO {
    private Long sessionId;
    private double latitude;
    private double longitude;
    private String qrToken;
}
