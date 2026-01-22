package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.request.ChangePasswordRequestDTO;
import com.auratrack.engine.attendancesystem.entity.User;
import com.auratrack.engine.attendancesystem.enums.Role;
import com.auratrack.engine.attendancesystem.repository.UserRepository;
import com.auratrack.engine.attendancesystem.service.UserService;
import com.auratrack.engine.attendancesystem.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final SecurityUtil securityUtil;

    @Override
    public void changePassword(String username, ChangePasswordRequestDTO request) {
        // 1. Validate new password match confirmation
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("New passwords do not match");
        }

        // 2. Get current user
        User user = userRepository.findByUsernameAndIsActiveTrue(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // 3. Verify current password
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Current password is incorrect");
        }

        // 4. Update password
        String encodedNewPassword = passwordEncoder.encode(request.getNewPassword());
        user.setPassword(encodedNewPassword);
        userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        Optional<User> user = userRepository.findByIdAndIsActiveTrue(id);
        if  (user.isPresent()) {
            User deletedUser = user.get();
            deletedUser.setActive(false);
            deletedUser.setDeletedAt(LocalDateTime.now());
            deletedUser.setDeletedBy(securityUtil.getUsername());
            userRepository.save(deletedUser);
            log.info("User with id {} has been deleted", id);
        }
    }

    @Override
    public User addUser(String username) {
        long userCount = userRepository.countByUsername(username);
        String suffix = (userCount > 0) ? String.valueOf(userCount) : "";
        String newUsername = username + suffix;
        User user = User.builder()
                .username(newUsername)
                .password(passwordEncoder.encode(username))
                .role(Role.STUDENT)
                .build();
        return userRepository.save(user);
    }
}
