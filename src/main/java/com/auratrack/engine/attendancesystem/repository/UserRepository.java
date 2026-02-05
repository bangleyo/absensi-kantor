package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByIdAndIsActiveTrue(Long aLong);
    Optional<User> findByUsernameAndIsActiveTrue(String username);
    long countByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByUsernameAndIsActiveTrue(String username);
}