package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.dto.AttendanceDetailDTO;
import com.auratrack.engine.attendancesystem.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
    @Query("SELECT new com.auratrack.engine.attendancesystem.dto.AttendanceDetailDTO(" +
            "a.id, a.timestamp, a.valid, s.nim, s.name) " +
            "FROM Attendance a " +
            "JOIN a.student s " + // Perhatikan: JOIN ke properti 'student' di entity Attendance
            "WHERE a.classSession.id = :classSessionId")
    List<AttendanceDetailDTO> findAttendanceDetailsBySessionId(@Param("classSessionId") Long classSessionId);
    Optional<Attendance> findByClassSessionIdAndStudentNim(Long id, String username);
    List<Attendance> findByClassSessionId(Long classSessionId);
}
