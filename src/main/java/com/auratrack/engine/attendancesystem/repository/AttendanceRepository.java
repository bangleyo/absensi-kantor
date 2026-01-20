package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
    Optional<Attendance> findByClassSessionIdAndStudentNim(Long id, String username);
    List<Attendance> findByClassSessionId(Long classSessionId);
}
