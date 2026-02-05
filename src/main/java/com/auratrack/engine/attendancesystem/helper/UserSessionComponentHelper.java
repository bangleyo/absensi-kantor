package com.auratrack.engine.attendancesystem.helper;

import com.auratrack.engine.attendancesystem.entity.Employee;
import com.auratrack.engine.attendancesystem.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserSessionComponentHelper {
    private final EmployeeRepository employeeRepository;

    public String getCurrentEmployeeCode() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("User tidak terautentikasi");
        }

        String username = authentication.getName();

        // Panggil Repository secara aman karena ini adalah Bean
        return employeeRepository.findByUser_Username(username)
                .map(Employee::getEmployeeCode)
                .orElseThrow(() -> new RuntimeException("Data karyawan tidak ditemukan untuk user: " + username));
    }

    public Employee getCurrentEmployee() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        return employeeRepository.findByUser_Username(username)
                .orElseThrow(() -> new RuntimeException("Karyawan tidak ditemukan"));
    }
}
