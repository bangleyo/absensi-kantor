package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.request.ChangePasswordRequestDTO;

public interface UserService {
    void changePassword(String username, ChangePasswordRequestDTO request);
}
