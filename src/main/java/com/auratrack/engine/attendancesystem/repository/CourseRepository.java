package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findAllByIsActiveTrue();
    Optional<Course> findByIdAndIsActiveTrue(Long courseId);
}
