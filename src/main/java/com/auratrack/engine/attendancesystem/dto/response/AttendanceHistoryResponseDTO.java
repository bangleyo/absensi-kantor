package com.auratrack.engine.attendancesystem.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class AttendanceHistoryResponseDTO {
    private Long id;
    private String employeeCode;
    private String employeeName; // Langsung nama, bukan object Employee
    private String department;
    private LocalDate date;

    private LocalDateTime clockInTime;
    private LocalDateTime clockOutTime;
    private Double clockInLatitude;
    private Double clockOutLongitude;
    private Double clockInLongitude;
    private Double clockOutLatitude;

    private String notes;
}
