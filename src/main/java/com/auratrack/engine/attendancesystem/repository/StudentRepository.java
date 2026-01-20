package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findAllByIsActiveTrue();
    Optional<Student> findByIdAndIsActiveTrue(Long id);
    Optional<Student> findByUserUsernameAndIsActiveTrue(String username);
    Optional<Student> findByNimAndIsActiveTrue(String nim);
    Optional<Student> findByUserIdAndIsActiveTrue(Long userId);
    List<Student> findAllByNimInAndIsActiveTrue(List<String> nim);
}
