package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.CourseRequestDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<?> getCourses() {
        return GlobalResponseHandler.buildSuccessResponse(courseService.getCourses(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody @Valid CourseRequestDTO courseRequestDTO) {
        courseService.addCourse(courseRequestDTO);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil Menambah Course", HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable("id") Long id, @RequestBody @Valid CourseRequestDTO courseRequestDTO) {
        courseService.updateCourse(id, courseRequestDTO);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil Mengubah Course", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable("id") Long id) {
        courseService.deleteCourse(id);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil Mengubah Course", HttpStatus.OK);
    }
}
