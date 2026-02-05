package com.auratrack.engine.attendancesystem.repository;

import com.auratrack.engine.attendancesystem.entity.QrToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QrTokenRepository extends JpaRepository<QrToken, Long> {
    Optional<QrToken> findByTokenCode(String tokenCode);
    Optional<QrToken> findTopByOrderByCreatedAtDesc();
}
