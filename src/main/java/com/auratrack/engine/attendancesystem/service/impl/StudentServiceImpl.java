package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.StudentDTO;
import com.auratrack.engine.attendancesystem.dto.request.StudentRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.ErrorResponseDTO;
import com.auratrack.engine.attendancesystem.dto.response.GlobalResponseDTO;
import com.auratrack.engine.attendancesystem.entity.Student;
import com.auratrack.engine.attendancesystem.entity.User;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.repository.StudentRepository;
import com.auratrack.engine.attendancesystem.service.StudentService;
import com.auratrack.engine.attendancesystem.service.UserService;
import com.auratrack.engine.attendancesystem.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final SecurityUtil securityUtil;
    private final UserService userService;

    @Override
    public void addStudent(StudentRequestDTO studentRequestDTO) {
        if (!securityUtil.isAdmin()) {
            throw new AccessDeniedException("Admin required");
        }

        User user = userService.addUser(
                Objects.isNull(studentRequestDTO.getUsername()) ?
                        this.generateUsernameByName(studentRequestDTO.getName()) : studentRequestDTO.getUsername()
        );

        Student student = Student.builder()
                .user(user)
                .name(studentRequestDTO.getName())
                .nim(studentRequestDTO.getNim())
                .major(studentRequestDTO.getMajor())
                .build();
        studentRepository.save(student);
    }

    @Override
    public List<StudentDTO> getStudents() {
        List<Student> students = studentRepository.findAllByIsActiveTrue();
        return students.stream().map(student -> StudentDTO.builder()
                .id(student.getId())
                .name(student.getName())
                .nim(student.getNim())
                .major(student.getMajor())
                .build()).toList();
    }

    @Override
    public void updateStudent(Long id, StudentRequestDTO studentRequestDTO) {
        Optional<Student> student = studentRepository.findByIdAndIsActiveTrue(id);
        if (student.isPresent()) {
            Student updatedStudent = student.get();
            updatedStudent.setName(studentRequestDTO.getName());
            updatedStudent.setNim(studentRequestDTO.getNim());
            updatedStudent.setMajor(studentRequestDTO.getMajor());
            studentRepository.save(updatedStudent);
        }
    }

    @Override
    public void deleteStudent(Long id) {
        Optional<Student> student = studentRepository.findByIdAndIsActiveTrue(id);
        if (student.isPresent()) {
            Student deletedStudent = student.get();
            User user = deletedStudent.getUser();
            userService.deleteUser(user.getId());
            deletedStudent.setActive(false);
            deletedStudent.setDeletedAt(LocalDateTime.now());
            deletedStudent.setDeletedBy(securityUtil.getUsername());
            studentRepository.save(deletedStudent);
            log.info("User with id {} has been deleted", id);
        }
    }

    @Override
    public List<StudentDTO> getStudentsByListNim(List<String> nim) {
        List<Student> students = studentRepository.findAllByNimInAndIsActiveTrue(nim);
        return students.stream().map(student -> StudentDTO.builder()
                    .id(student.getId())
                    .name(student.getName())
                    .nim(student.getNim())
                    .build()
        ).toList();
    }

    private String generateUsernameByName(String name) {
        return name.split(" ")[0].toLowerCase();
    }
}
