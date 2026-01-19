package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.StudentCourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student_course")
@RequiredArgsConstructor
public class StudentCourseController {
    private final StudentCourseService studentCourseService;

    @GetMapping("/enrolled")
    public ResponseEntity<?> getEnrolledCourses(@AuthenticationPrincipal UserDetails user) {
        return GlobalResponseHandler.buildSuccessResponse(studentCourseService.getEnrolledCourses(user.getUsername()), HttpStatus.OK);
    }

    @PostMapping("/students/{nim}/courses/{courseId}")
    public ResponseEntity<?> enrollCourse(@PathVariable String nim,
                                          @PathVariable Long courseId) {
        studentCourseService.enrollCourse(nim, courseId);
        return GlobalResponseHandler.buildSuccessResponse("Success enroll the course", HttpStatus.OK);
    }
}
