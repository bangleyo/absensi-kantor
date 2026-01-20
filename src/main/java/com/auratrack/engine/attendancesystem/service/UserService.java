package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.request.ChangePasswordRequestDTO;
import com.auratrack.engine.attendancesystem.entity.User;

public interface UserService {
    void changePassword(String username, ChangePasswordRequestDTO request);
    void deleteUser(Long id);
    User addUser(String username);
}
