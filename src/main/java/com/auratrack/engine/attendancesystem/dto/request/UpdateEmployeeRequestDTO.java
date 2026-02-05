package com.auratrack.engine.attendancesystem.dto.request;

import lombok.Data;

@Data
public class UpdateEmployeeRequestDTO {
    private String fullName;
    private String department;
    private String position;
}
