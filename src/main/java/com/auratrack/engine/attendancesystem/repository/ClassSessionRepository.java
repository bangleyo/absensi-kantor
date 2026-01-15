package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.ClassSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClassSessionRepository extends JpaRepository<ClassSession, Integer> {
    Optional<ClassSession> findById(Long sessionId);
}
