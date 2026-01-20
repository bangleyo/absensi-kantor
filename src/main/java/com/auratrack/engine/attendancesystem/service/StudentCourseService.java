package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.response.StudentCourseResponseDTO;

import java.util.List;

public interface StudentCourseService {
    List<StudentCourseResponseDTO> getEnrolledCourses(String username);
    void enrollCourse(String nim, Long courseId);
    void deleteStudentCourse(Long id);
}
