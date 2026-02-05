package com.auratrack.engine.attendancesystem.controller.auth;

import com.auratrack.engine.attendancesystem.dto.request.AuthenticationRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.EmployeeResponseDTO;
import com.auratrack.engine.attendancesystem.dto.response.ErrorResponseDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.helper.UserSessionComponentHelper;
import com.auratrack.engine.attendancesystem.service.AuthenticationService;
import com.auratrack.engine.attendancesystem.service.EmployeeService;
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
    private final UserSessionComponentHelper userSessionComponentHelper;
    private final EmployeeService employeeService;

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

    @GetMapping("/getMyInfo")
    public ResponseEntity<?> getMyInfo() {
        try {
            EmployeeResponseDTO employee = employeeService.getEmployeeByCode(userSessionComponentHelper.getCurrentEmployeeCode());
            return GlobalResponseHandler.buildSuccessResponse(employee, HttpStatus.OK);
        } catch (Exception e) {
            return GlobalResponseHandler.buildErrorResponse(
                    new ErrorResponseDTO("NOT_FOUND", e.getMessage()), HttpStatus.NOT_FOUND);
        }
    }
}
