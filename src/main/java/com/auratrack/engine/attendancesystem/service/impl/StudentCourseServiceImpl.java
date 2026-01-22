package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.request.StudentCourseCreateRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.StudentCourseResponseDTO;
import com.auratrack.engine.attendancesystem.entity.Course;
import com.auratrack.engine.attendancesystem.entity.Student;
import com.auratrack.engine.attendancesystem.entity.StudentCourse;
import com.auratrack.engine.attendancesystem.helper.TimeHelper;
import com.auratrack.engine.attendancesystem.repository.CourseRepository;
import com.auratrack.engine.attendancesystem.repository.StudentCourseRepository;
import com.auratrack.engine.attendancesystem.repository.StudentRepository;
import com.auratrack.engine.attendancesystem.service.StudentCourseService;
import com.auratrack.engine.attendancesystem.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentCourseServiceImpl implements StudentCourseService {

    private final StudentCourseRepository studentCourseRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final SecurityUtil  securityUtil;

    public List<StudentCourseResponseDTO> getEnrolledCourses(String nim) {
        List<StudentCourseResponseDTO> result = new ArrayList<>();
        List<StudentCourse> studentCourses = studentCourseRepository.findEnrolledCoursesByStudent(nim);
        studentCourses.forEach(studentCourse -> {
            StudentCourseResponseDTO dto = StudentCourseResponseDTO.builder()
                    .id(studentCourse.getId())
                    .code(studentCourse.getCourse().getCode())
                    .name(studentCourse.getCourse().getName())
                    .enrolledAt(TimeHelper.formatEnrolledDate(studentCourse.getEnrolledAt())).build();
            result.add(dto);
        });
        return result;
    }

    @Override
    public void enrollCourse(StudentCourseCreateRequestDTO requestDTO) {
        // 1. Validate student exists & active
        Student student = studentRepository.findByNimAndIsActiveTrue(requestDTO.getNim())
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + requestDTO.getNim()));

        // 2. Validate course exists & active
        Course course = courseRepository.findByIdAndIsActiveTrue(requestDTO.getCourseId())
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + requestDTO.getCourseId()));

        // 3. Check already enrolled
        if (studentCourseRepository.findByStudentNimAndCourseId(requestDTO.getNim(), requestDTO.getCourseId()).isPresent()) {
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
                requestDTO.getNim(), student.getName(), course);
    }

    @Override
    public void deleteStudentCourse(Long id) {
        Optional<StudentCourse> studentCourse = studentCourseRepository.findByIdAndIsActiveTrue(id);
        if (studentCourse.isPresent()) {
            StudentCourse deletedSC =  studentCourse.get();
            deletedSC.setActive(false);
            deletedSC.setDeletedAt(LocalDateTime.now());
            deletedSC.setDeletedBy(securityUtil.getUsername());
            studentCourseRepository.save(deletedSC);
            log.info("Success Deleted Student Course {}", deletedSC);
        }
    }
}
