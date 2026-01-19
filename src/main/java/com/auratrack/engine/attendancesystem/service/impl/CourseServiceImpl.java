package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.CourseDTO;
import com.auratrack.engine.attendancesystem.dto.request.CourseRequestDTO;
import com.auratrack.engine.attendancesystem.entity.Course;
import com.auratrack.engine.attendancesystem.repository.CourseRepository;
import com.auratrack.engine.attendancesystem.service.CourseService;
import com.auratrack.engine.attendancesystem.util.SecurityUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final SecurityUtil securityUtil;

    @Override
    public List<CourseDTO> getCourses() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream()
                .map(course -> CourseDTO.builder()
                        .id(course.getId())
                        .name(course.getName())
                        .code(course.getCode())
                        .build()).toList();
    }

    @Override
    @Transactional
    public void addCourse(CourseRequestDTO courseRequestDTO) {
        if (!securityUtil.isAdmin()) {
            throw new AccessDeniedException("Admin required");
        }
        Course course = new Course();
        course.setName(courseRequestDTO.getName());
        course.setCode(courseRequestDTO.getCode());
        courseRepository.save(course);
    }
}
