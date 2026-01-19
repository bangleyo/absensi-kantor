package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.StudentDTO;
import com.auratrack.engine.attendancesystem.dto.request.StudentRequestDTO;
import com.auratrack.engine.attendancesystem.entity.Student;
import com.auratrack.engine.attendancesystem.entity.User;
import com.auratrack.engine.attendancesystem.enums.Role;
import com.auratrack.engine.attendancesystem.repository.StudentRepository;
import com.auratrack.engine.attendancesystem.repository.UserRepository;
import com.auratrack.engine.attendancesystem.service.StudentService;
import com.auratrack.engine.attendancesystem.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final SecurityUtil securityUtil;

    @Override
    @Transactional
    public void addStudent(StudentRequestDTO studentRequestDTO) {
        if (!securityUtil.isAdmin()) {
            throw new AccessDeniedException("Admin required");
        }
        User user = new User()
                .setUsername(studentRequestDTO.getUsername())
                .setPassword(passwordEncoder.encode("password"))
                .setRole(Role.STUDENT);
        Student student = new Student()
                .setName(studentRequestDTO.getName())
                .setNim(studentRequestDTO.getNim());
        userRepository.save(user);
        studentRepository.save(student);
    }

    @Override
    public List<StudentDTO> getStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(student -> StudentDTO.builder()
                .id(student.getId())
                .name(student.getName())
                .nim(student.getNim())
                .build()).toList();
    }
}
