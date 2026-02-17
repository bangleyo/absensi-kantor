package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.ChangePasswordRequestDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @AuthenticationPrincipal UserDetails user,
            @Valid @RequestBody ChangePasswordRequestDTO request) {
        userService.changePassword(user.getUsername(), request);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil mengganti password", HttpStatus.OK);
    }
}
