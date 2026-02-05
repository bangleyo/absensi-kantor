package com.auratrack.engine.attendancesystem.dto.request;

import lombok.Data;

@Data
public class CreateEmployeeRequestDTO {
    // Data Akun Login
    private String username;
    private String password;
    private String role; // HR atau STAFF

    // Data Karyawan
    private String employeeCode;
    private String fullName;
    private String department;
    private String position;
}
