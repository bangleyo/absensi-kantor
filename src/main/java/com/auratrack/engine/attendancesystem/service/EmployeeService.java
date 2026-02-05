package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.request.CreateEmployeeRequestDTO;
import com.auratrack.engine.attendancesystem.dto.request.UpdateEmployeeRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO createEmployee(CreateEmployeeRequestDTO request);
    List<EmployeeResponseDTO> getAllEmployees();
    EmployeeResponseDTO updateEmployee(String code, UpdateEmployeeRequestDTO request);
    EmployeeResponseDTO getEmployeeByCode(String code);
    void deleteEmployee(String code);
    String getEmployeeCodeByUsername(String username);
}
