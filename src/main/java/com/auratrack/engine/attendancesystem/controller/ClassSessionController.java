package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.CreateClassSessionRequestDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.ClassSessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/class_session")
@RequiredArgsConstructor
public class ClassSessionController {
    private final ClassSessionService classSessionService;

    @GetMapping
    public ResponseEntity<?> getClassSessions(@AuthenticationPrincipal UserDetails userDetails) {
        return GlobalResponseHandler.buildSuccessResponse(classSessionService.getClassSessions(userDetails), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getClassSessions(@PathVariable long id) {
        return GlobalResponseHandler.buildSuccessResponse(classSessionService.getClassSession(id), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<?> createSession(
            @Valid @RequestBody CreateClassSessionRequestDTO request) {
          classSessionService.createSession(request);
        return GlobalResponseHandler.buildSuccessResponse("Success Add Class Session", HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> getClassSessions(@PathVariable long id, @RequestBody CreateClassSessionRequestDTO request) {
        classSessionService.updateClassSession(id, request);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil mengubah sesi kelas", HttpStatus.OK);
    }

    @GetMapping("/today/active")
    public ResponseEntity<?> getTodaysActiveSessions(@AuthenticationPrincipal UserDetails user) {
        return GlobalResponseHandler.buildSuccessResponse(classSessionService.getTodaysActiveSessions(user.getUsername()), HttpStatus.OK);
    }

    @GetMapping("/today/active/all")
    public ResponseEntity<?> getAllTodaysActiveSessions(@AuthenticationPrincipal UserDetails user) {
        return GlobalResponseHandler.buildSuccessResponse(classSessionService.getAllTodaysActiveSessions(user), HttpStatus.OK);
    }
}
