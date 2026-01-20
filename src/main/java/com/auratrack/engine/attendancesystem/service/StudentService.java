package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.StudentDTO;
import com.auratrack.engine.attendancesystem.dto.request.StudentRequestDTO;

import java.util.List;

public interface StudentService {
    void addStudent(StudentRequestDTO studentRequestDTO);
    List<StudentDTO> getStudents();
    void updateStudent(Long id, StudentRequestDTO studentRequestDTO);
    void deleteStudent(Long id);
    List<StudentDTO> getStudentsByListNim(List<String> nim);
}
