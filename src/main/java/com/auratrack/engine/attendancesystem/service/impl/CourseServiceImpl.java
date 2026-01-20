package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.CourseDTO;
import com.auratrack.engine.attendancesystem.dto.request.CourseRequestDTO;
import com.auratrack.engine.attendancesystem.entity.Course;
import com.auratrack.engine.attendancesystem.repository.CourseRepository;
import com.auratrack.engine.attendancesystem.service.CourseService;
import com.auratrack.engine.attendancesystem.util.SecurityUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final SecurityUtil securityUtil;

    @Override
    public List<CourseDTO> getCourses() {
        List<Course> courses = courseRepository.findAllByIsActiveTrue();
        return courses.stream()
                .map(course -> CourseDTO.builder()
                        .id(course.getId())
                        .name(course.getName())
                        .code(course.getCode())
                        .build()).toList();
    }

    @Override
    public void updateCourse(Long id, CourseRequestDTO courseRequestDTO) {
        Optional<Course> course = courseRepository.findById(id);
        if (course.isPresent()) {
            Course updatedCourse = course.get();
            updatedCourse.setName(courseRequestDTO.getName());
            updatedCourse.setCode(courseRequestDTO.getCode());
            courseRepository.save(updatedCourse);
            log.info("Course updated successfully");
        }
    }

    @Override
    public void deleteCourse(Long id) {
        Optional<Course> course = courseRepository.findByIdAndIsActiveTrue(id);
        if  (course.isPresent()) {
            Course deletedCourse = course.get();
            deletedCourse.setActive(false);
            deletedCourse.setDeletedAt(LocalDateTime.now());
            deletedCourse.setDeletedBy(securityUtil.getUsername());
            courseRepository.save(deletedCourse);
            log.info("Course deleted successfully");
        }
    }

    @Override
    @Transactional
    public void addCourse(CourseRequestDTO courseRequestDTO) {
        Course course = new Course();
        course.setName(courseRequestDTO.getName());
        course.setCode(courseRequestDTO.getCode());
        courseRepository.save(course);
    }
}
