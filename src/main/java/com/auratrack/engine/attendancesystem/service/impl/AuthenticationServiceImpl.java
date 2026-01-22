package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.request.AuthenticationRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.AuthenticationResponseDTO;
import com.auratrack.engine.attendancesystem.entity.Student;
import com.auratrack.engine.attendancesystem.entity.User;
import com.auratrack.engine.attendancesystem.enums.Role;
import com.auratrack.engine.attendancesystem.repository.StudentRepository;
import com.auratrack.engine.attendancesystem.repository.UserRepository;
import com.auratrack.engine.attendancesystem.service.AuthenticationService;
import com.auratrack.engine.attendancesystem.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final StudentRepository studentRepository;

    @Override
    public AuthenticationResponseDTO login(AuthenticationRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        User user = userRepository.findByUsernameAndIsActiveTrue(request.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        String jwtToken = jwtService.generateToken(user);
        AuthenticationResponseDTO responseDTO = AuthenticationResponseDTO.builder()
                .token(jwtToken)
                .role(user.getRole().name())
                .username(user.getUsername())
                .build();
        if (Objects.equals(user.getRole(), Role.STUDENT)) {
            Student student = studentRepository.findByUserIdAndIsActiveTrue(user.getId()).orElseThrow(() -> new RuntimeException("Student not found"));
            responseDTO.setName(student.getName());
            responseDTO.setNim(student.getNim());
            responseDTO.setMajor(student.getMajor());
        }
        return responseDTO;
    }

    @Override
    public void register(AuthenticationRequestDTO request) {
        User user = new User()
                .setUsername(request.getUsername())
                .setPassword(passwordEncoder.encode(request.getPassword()))
                .setRole(Role.ADMIN);
        userRepository.save(user);
    }
}
