package com.auratrack.engine.attendancesystem.controller;

import com.auratrack.engine.attendancesystem.dto.request.StudentRequestDTO;
import com.auratrack.engine.attendancesystem.helper.GlobalResponseHandler;
import com.auratrack.engine.attendancesystem.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    @GetMapping
    public ResponseEntity<?> getStudents(){
        return GlobalResponseHandler.buildSuccessResponse(studentService.getStudents(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addStudent(@RequestBody @Valid StudentRequestDTO studentRequestDTO) {
        studentService.addStudent(studentRequestDTO);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil Menambah Mahasiswa", HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody @Valid StudentRequestDTO studentRequestDTO) {
        studentService.updateStudent(id, studentRequestDTO);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil Mengubah Data Mahasiswa", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return GlobalResponseHandler.buildSuccessResponse("Berhasil Menghapus Data Mahasiswa", HttpStatus.OK);
    }
}
