package com.auratrack.engine.attendancesystem.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeResponseDTO {private String employeeCode;
    private String fullName;
    private String department;
    private String position;
    private String username;
    private String role;
    private Boolean isActive;
}
