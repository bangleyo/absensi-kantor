package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.request.CreateClassSessionRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.ClassSessionResponseDTO;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public interface ClassSessionService {
    List<ClassSessionResponseDTO> getTodaysActiveSessions(String username);
    List<ClassSessionResponseDTO> getAllTodaysActiveSessions(UserDetails user);
    void createSession(CreateClassSessionRequestDTO request);
    List<ClassSessionResponseDTO> getClassSessions(UserDetails user);
    ClassSessionResponseDTO getClassSessionsById(Long id);
    void updateClassSession(Long id, CreateClassSessionRequestDTO request);
    void deleteClassSession(Long id);
}
