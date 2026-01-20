package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.StudentCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentCourseRepository extends JpaRepository<StudentCourse, Long> {
    Optional<StudentCourse> findByIdAndIsActiveTrue(Long id);
    @Query(value = """
    SELECT sc.*
    FROM studentcourse sc 
    JOIN courses c ON sc.course_id = c.id 
    WHERE sc.student_nim = :nim AND sc.is_active = 1 AND c.is_active = 1
    """, nativeQuery = true)
    List<StudentCourse> findEnrolledCoursesByStudent(@Param("nim") String nim);

    Optional<StudentCourse> findByStudentNimAndCourseId(String nim, Long courseId);
}
