package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.CourseDTO;
import com.auratrack.engine.attendancesystem.dto.request.CourseRequestDTO;

import java.util.List;

public interface CourseService {
    void addCourse(CourseRequestDTO courseRequestDTO);
    List<CourseDTO> getCourses();
    void updateCourse(Long id, CourseRequestDTO courseRequestDTO);
    void deleteCourse(Long id);
}
