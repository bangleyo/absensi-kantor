package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.ClassSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassSessionRepository extends JpaRepository<ClassSession, Long> {
    Optional<ClassSession> findById(Long sessionId);
    @Query(value = """
        SELECT DISTINCT cs.* FROM class_sessions cs
        JOIN courses c ON cs.course_id = c.id
        JOIN studentcourse sc ON c.id = sc.course_id
        WHERE sc.student_nim = :nim
        AND sc.is_active = 1
        AND c.is_active = 1
        AND DATE(cs.start_time) = CURDATE()
        AND NOW() BETWEEN cs.start_time AND cs.end_time
        """, nativeQuery = true)
    List<ClassSession> findTodaysActiveSessionsForStudent(@Param("nim") String nim);
    @Query(value = """
        SELECT DISTINCT cs.* FROM class_sessions cs
        JOIN courses c ON cs.course_id = c.id
        AND c.is_active = 1
        AND DATE(cs.start_time) = CURDATE()
        AND NOW() BETWEEN cs.start_time AND cs.end_time
        """, nativeQuery = true)
    List<ClassSession> findAllTodaysActiveSessionsForStudent();
}
