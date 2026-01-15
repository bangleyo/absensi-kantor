package com.auratrack.engine.attendancesystem.controller.auth;

import com.auratrack.engine.attendancesystem.dto.request.AuthenticationRequestDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @GetMapping
    public ResponseEntity<?> test() {
        return GlobalResponseHandler.buildSuccessResponse("Test Okay", HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid AuthenticationRequestDTO request) {
        return GlobalResponseHandler.buildSuccessResponse(authenticationService.login(request), HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid AuthenticationRequestDTO request) {
        authenticationService.register(request);
        return GlobalResponseHandler.buildSuccessResponse("Success", HttpStatus.OK);
    }
}
