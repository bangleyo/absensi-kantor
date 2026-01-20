package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.StudentCourseCreateRequestDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.StudentCourseService;
import jakarta.validation.Valid;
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

    @GetMapping("/enrolled/{nim}")
    public ResponseEntity<?> getEnrolledCourses(@PathVariable String nim) {
        return GlobalResponseHandler.buildSuccessResponse(studentCourseService.getEnrolledCourses(nim), HttpStatus.OK);
    }

    @PostMapping("/students/{nim}/courses/{courseId}")
    public ResponseEntity<?> enrollCourse(@PathVariable String nim,
                                          @PathVariable Long courseId) {
        studentCourseService.enrollCourse(nim, courseId);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil Mengambil Matakuliah", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudentCourse(@PathVariable Long id) {
        studentCourseService.deleteStudentCourse(id);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil Menghapus Matakuliah Mahasiwa", HttpStatus.OK);
    }
}
