package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findByUserUsernameAndIsActiveTrue(String username);
    Optional<Student> findByNimAndIsActiveTrue(String nim);
    Optional<Student> findByUserIdAndIsActiveTrue(Long userId);
}
