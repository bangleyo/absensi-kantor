package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.response.StudentCourseResponseDTO;
import com.auratrack.engine.attendancesystem.entity.Course;
import com.auratrack.engine.attendancesystem.entity.Student;
import com.auratrack.engine.attendancesystem.entity.StudentCourse;
import com.auratrack.engine.attendancesystem.helper.ClassSessionHelper;
import com.auratrack.engine.attendancesystem.repository.CourseRepository;
import com.auratrack.engine.attendancesystem.repository.StudentCourseRepository;
import com.auratrack.engine.attendancesystem.repository.StudentRepository;
import com.auratrack.engine.attendancesystem.service.StudentCourseService;
import com.auratrack.engine.attendancesystem.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentCourseServiceImpl implements StudentCourseService {

    private final StudentCourseRepository studentCourseRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final SecurityUtil  securityUtil;

    public List<StudentCourseResponseDTO> getEnrolledCourses(String username) {
        // 1. Validate student exists & active
        Student student = studentRepository
                .findByUserUsernameAndIsActiveTrue(username)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        List<StudentCourseResponseDTO> result = new ArrayList<>();
        List<StudentCourse> studentCourses = studentCourseRepository.findEnrolledCoursesByStudent(student.getNim());
        studentCourses.forEach(studentCourse -> {
            StudentCourseResponseDTO dto = StudentCourseResponseDTO.builder()
                    .code(studentCourse.getCourse().getCode())
                    .name(studentCourse.getCourse().getName())
                    .enrolledAt(ClassSessionHelper.formatEnrolledDate(studentCourse.getEnrolledAt())).build();
            result.add(dto);
        });
        return result;
    }

    @Override
    public void enrollCourse(String nim, Long courseId) {
        if (!securityUtil.isAdmin()) {
            throw new AccessDeniedException("Admin required");
        }

        // 1. Validate student exists & active
        Student student = studentRepository.findByNimAndIsActiveTrue(nim)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + nim));

        // 2. Validate course exists & active
        Course course = courseRepository.findByIdAndIsActiveTrue(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + courseId));

        // 3. Check already enrolled
        if (studentCourseRepository.findByStudentNimAndCourseId(nim, courseId).isPresent()) {
            throw new IllegalStateException("This student already enrolled in " + course.getName());
        }

        // 4. Create enrollment
        StudentCourse enrollment = StudentCourse.builder()
                .student(student)
                .course(course)
                .enrolledAt(LocalDateTime.now())
                .build();

        studentCourseRepository.save(enrollment);
        log.info("{} enrolled {} in course {}",
                nim, student.getName(), course);
    }
}
