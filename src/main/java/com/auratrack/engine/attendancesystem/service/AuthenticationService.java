package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.request.AuthenticationRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.AuthenticationResponseDTO;

public interface AuthenticationService {
    AuthenticationResponseDTO login(AuthenticationRequestDTO request);

    void register(AuthenticationRequestDTO request);
}
