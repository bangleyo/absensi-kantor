package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.request.CreateEmployeeRequestDTO;
import com.auratrack.engine.attendancesystem.dto.request.UpdateEmployeeRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.EmployeeResponseDTO;
import com.auratrack.engine.attendancesystem.entity.Employee;
import com.auratrack.engine.attendancesystem.entity.User;
import com.auratrack.engine.attendancesystem.enums.Role;
import com.auratrack.engine.attendancesystem.repository.EmployeeRepository;
import com.auratrack.engine.attendancesystem.repository.UserRepository;
import com.auratrack.engine.attendancesystem.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Inject PasswordEncoder

    // --- CREATE ---
    @Transactional
    public EmployeeResponseDTO createEmployee(CreateEmployeeRequestDTO request) {
        // 1. Validasi Unik
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username sudah digunakan!");
        }
        if (employeeRepository.existsByEmployeeCode(request.getEmployeeCode())) {
            throw new RuntimeException("Kode Karyawan (NIK) sudah digunakan!");
        }

        // 2. Buat User (Akun Login)
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword())) // Hash password
                .role(Role.valueOf(request.getRole().toUpperCase())) // HR atau STAFF
                .build();

        userRepository.save(user);

        // 3. Buat Employee (Data Profil)
        Employee employee = Employee.builder()
                .employeeCode(request.getEmployeeCode())
                .fullName(request.getFullName())
                .department(request.getDepartment())
                .position(request.getPosition())
                .user(user) // Link ke User
                .build();

        employeeRepository.save(employee);

        return mapToDTO(employee);
    }

    // --- READ (ALL) ---
    public List<EmployeeResponseDTO> getAllEmployees() {
        // Hanya ambil yang aktif (Soft Delete logic)
        // Jika belum ada method findAllByIsActiveTrue, pakai findAll() biasa dulu.
        return employeeRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // --- READ (BY CODE) ---
    public EmployeeResponseDTO getEmployeeByCode(String code) {
        Employee employee = employeeRepository.findByEmployeeCode(code)
                .orElseThrow(() -> new RuntimeException("Karyawan tidak ditemukan"));
        return mapToDTO(employee);
    }

    // --- UPDATE ---
    @Transactional
    public EmployeeResponseDTO updateEmployee(String code, UpdateEmployeeRequestDTO request) {
        Employee employee = employeeRepository.findByEmployeeCode(code)
                .orElseThrow(() -> new RuntimeException("Karyawan tidak ditemukan"));

        // Update fields
        employee.setFullName(request.getFullName());
        employee.setDepartment(request.getDepartment());
        employee.setPosition(request.getPosition());

        employeeRepository.save(employee);
        return mapToDTO(employee);
    }

    // --- DELETE (SOFT DELETE) ---
    @Transactional
    public void deleteEmployee(String code) {
        Employee employee = employeeRepository.findByEmployeeCode(code)
                .orElseThrow(() -> new RuntimeException("Karyawan tidak ditemukan"));

        // Non-aktifkan Employee
        employee.setActive(false);

        // Non-aktifkan User login-nya juga
        if (employee.getUser() != null) {
            employee.getUser().setActive(false);
            userRepository.save(employee.getUser());
        }

        employeeRepository.save(employee);
    }

    @Override
    public String getEmployeeCodeByUsername(String username) {
        Employee employee = employeeRepository.findByUser_Username(username)
                .orElseThrow(() -> new RuntimeException("Data Karyawan tidak ditemukan untuk username: " + username));

        return employee.getEmployeeCode();
    }

    // Helper: Map Entity to DTO
    private EmployeeResponseDTO mapToDTO(Employee emp) {
        return EmployeeResponseDTO.builder()
                .employeeCode(emp.getEmployeeCode())
                .fullName(emp.getFullName())
                .department(emp.getDepartment())
                .position(emp.getPosition())
                .username(emp.getUser() != null ? emp.getUser().getUsername() : null)
                .role(emp.getUser() != null ? emp.getUser().getRole().name() : null)
                .isActive(emp.isActive()) // Ambil status aktif dari field baru (tambahkan ke Entity jika belum ada)
                .build();
    }
}
