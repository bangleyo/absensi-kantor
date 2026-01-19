package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByIdAndIsActiveTrue(Long courseId);
}
