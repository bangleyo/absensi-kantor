package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.CreateEmployeeRequestDTO;
import com.auratrack.engine.attendancesystem.dto.request.UpdateEmployeeRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.EmployeeResponseDTO;
import com.auratrack.engine.attendancesystem.dto.response.ErrorResponseDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.helper.UserSessionComponentHelper;
import com.auratrack.engine.attendancesystem.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    // 1. Create Employee (Simultaneous with User Account)
    @PostMapping
    public ResponseEntity<?> createEmployee(@RequestBody CreateEmployeeRequestDTO request) {
        try {
            EmployeeResponseDTO result = employeeService.createEmployee(request);
            return GlobalResponseHandler.buildSuccessResponse(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("CREATE_FAILED", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    // 2. Get All Employees
    @GetMapping
    public ResponseEntity<?> getAllEmployees() {
        List<EmployeeResponseDTO> employees = employeeService.getAllEmployees();
        return GlobalResponseHandler.buildSuccessResponse(employees, HttpStatus.OK);
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> getEmployeeByCode(@PathVariable String code) {
        try {
            EmployeeResponseDTO employee = employeeService.getEmployeeByCode(code);
            return GlobalResponseHandler.buildSuccessResponse(employee, HttpStatus.OK);
        } catch (Exception e) {
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("NOT_FOUND", e.getMessage()), HttpStatus.NOT_FOUND);
        }
    }

    // 4. Update Employee
    @PutMapping("/{code}")
    public ResponseEntity<?> updateEmployee(@PathVariable String code, @RequestBody UpdateEmployeeRequestDTO request) {
        try {
            EmployeeResponseDTO updated = employeeService.updateEmployee(code, request);
            return GlobalResponseHandler.buildSuccessResponse(updated, HttpStatus.OK);
        } catch (Exception e) {
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("UPDATE_FAILED", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    // 5. Delete Employee (Soft Delete)
    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String code) {
        try {
            employeeService.deleteEmployee(code);
            return GlobalResponseHandler.buildSuccessResponse("Karyawan berhasil dinonaktifkan", HttpStatus.OK);
        } catch (Exception e) {
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("DELETE_FAILED", e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }
}
