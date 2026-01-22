package com.auratrack.engine.attendancesystem.service.impl;

import com.auratrack.engine.attendancesystem.dto.CourseDTO;
import com.auratrack.engine.attendancesystem.dto.StudentSessionDTO;
import com.auratrack.engine.attendancesystem.dto.request.CreateClassSessionRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.ClassSessionResponseDTO;
import com.auratrack.engine.attendancesystem.entity.ClassSession;
import com.auratrack.engine.attendancesystem.entity.Course;
import com.auratrack.engine.attendancesystem.entity.Student;
import com.auratrack.engine.attendancesystem.helper.TimeHelper;
import com.auratrack.engine.attendancesystem.repository.ClassSessionRepository;
import com.auratrack.engine.attendancesystem.repository.CourseRepository;
import com.auratrack.engine.attendancesystem.repository.StudentRepository;
import com.auratrack.engine.attendancesystem.service.ClassSessionService;
import com.auratrack.engine.attendancesystem.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClassSessionServiceImpl implements ClassSessionService {

    private final ClassSessionRepository classSessionRepository;
    private final CourseRepository courseRepository;
    private final SecurityUtil securityUtil;
    private final StudentRepository studentRepository;

    @Override
    public void createSession(CreateClassSessionRequestDTO request) {
        // 1. Validate course exists & active
        Course course = courseRepository.findByIdAndIsActiveTrue(request.getCourseId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Course not found or inactive with id: " + request.getCourseId()));

        // 2. Validate time range
        validateTimeRange(request.getStartTime(), request.getEndTime());

        // 3. Generate QR token (unique)
        String qrToken = generateQrToken(course.getCode(), request.getStartTime());

        // 4. Create session
        ClassSession session = ClassSession.builder()
                .course(course)
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .lecturer(request.getLecturer())
                .place(request.getPlace())
                .qrToken(qrToken)
                .build();

        ClassSession saved = classSessionRepository.save(session);

        log.info("Class session created: ID={}, Course={}",
                saved.getId(), course.getCode());
    }

    @Override
    public List<ClassSessionResponseDTO> getClassSessions(UserDetails user) {
        if (!securityUtil.isAdmin()) {
            throw new AccessDeniedException("Admin required");
        }
        List<ClassSession> classSessions = classSessionRepository.findAllByIsActiveTrue();
        return convertClassSessionListToDTO(classSessions);
    }

    @Override
    public ClassSessionResponseDTO getClassSessionsById(Long id) {
        ClassSession classSession = classSessionRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new RuntimeException("Session not found"));
        ClassSessionResponseDTO dto = new ClassSessionResponseDTO();
        dto.setCourse(CourseDTO.builder()
                .id(classSession.getCourse().getId())
                .name(classSession.getCourse().getName())
                .code(classSession.getCourse().getCode()).build());
        dto.setId(classSession.getId());
        dto.setPlace(classSession.getPlace());
        dto.setLecturer(classSession.getLecturer());
        dto.setDuration(TimeHelper.calculateDuration(classSession.getStartTime(), classSession.getEndTime()));
        dto.setTimeRange(TimeHelper.getTimeRange(classSession.getStartTime(), classSession.getEndTime()));
        dto.setStartTime(classSession.getStartTime().toString());
        dto.setEndTime(classSession.getEndTime().toString());
        dto.setLatitude(classSession.getLatitude());
        dto.setLongitude(classSession.getLongitude());
        dto.setIsExpired(TimeHelper.isTimeExpiredAbsent(classSession.getEndTime()));
        return dto;
    }

    @Override
    public void updateClassSession(Long id, CreateClassSessionRequestDTO request) {
        ClassSession classSession = classSessionRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new RuntimeException("Session not found"));
        classSession.setStartTime(request.getStartTime());
        classSession.setEndTime(request.getEndTime());
        classSession.setLatitude(request.getLatitude());
        classSession.setLongitude(request.getLongitude());
        classSession.setPlace(request.getPlace());
        classSession.setLecturer(request.getLecturer());
        classSessionRepository.save(classSession);
    }

    @Override
    public void deleteClassSession(Long id) {
        Optional<ClassSession> classSession = classSessionRepository.findByIdAndIsActiveTrue(id);
        if (classSession.isPresent()) {
            ClassSession deletedClassSession = classSession.get();
            deletedClassSession.setActive(Boolean.FALSE);
            deletedClassSession.setDeletedAt(LocalDateTime.now());
            deletedClassSession.setDeletedBy(securityUtil.getUsername());
            classSessionRepository.save(deletedClassSession);
            log.info("ClassSession with id {} has been deleted", id);
        }
    }

    private void validateTimeRange(LocalDateTime start, LocalDateTime end) {
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Start time cannot be after end time");
        }
        if (Duration.between(start, end).toHours() > 8) {
            throw new IllegalArgumentException("Session duration cannot exceed 8 hours");
        }
    }

    private String generateQrToken(String courseCode, LocalDateTime startTime) {
        return courseCode + "_" +
                startTime.format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmm")) +
                "_" + UUID.randomUUID().toString().substring(0, 4);
    }

    @Override
    public List<ClassSessionResponseDTO> getTodaysActiveSessions(String username) {
        Student student = studentRepository
                .findByUserUsernameAndIsActiveTrue(username)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        List<StudentSessionDTO> sessions = classSessionRepository.findTodayActiveSessionsWithStatus(student.getNim());
        return sessions.stream().map(s -> ClassSessionResponseDTO.builder()
                .id(s.getId())
                .course(CourseDTO.builder().name(s.getCourseName()).build())
                .lecturer(s.getLecturer())
                .place(s.getPlace())
                .duration(TimeHelper.calculateDuration(s.getStartTime(), s.getEndTime()))
                .timeRange(TimeHelper.getTimeRange(s.getStartTime(), s.getEndTime()))
                .hasAttended(s.getIsAttended() > 0)
                .build()
        ).toList();
    }

    @Override
    public List<ClassSessionResponseDTO> getAllTodaysActiveSessions(UserDetails user) {
        if (!securityUtil.isAdmin()) {
            throw new AccessDeniedException("Admin required");
        }
        List<ClassSession> classSessions = classSessionRepository.findAllTodayActiveSessions();
        return convertClassSessionListToDTO(classSessions);
    }
    
    private List<ClassSessionResponseDTO> convertClassSessionListToDTO(List<ClassSession> classSessions) {
        List<ClassSessionResponseDTO> classSessionResponseDTOList = new ArrayList<>();
        classSessions.forEach(classSession -> {
            ClassSessionResponseDTO dto = new ClassSessionResponseDTO();
            dto.setCourse(CourseDTO.builder()
                    .id(classSession.getCourse().getId())
                    .name(classSession.getCourse().getName())
                    .code(classSession.getCourse().getCode()).build());
            dto.setId(classSession.getId());
            dto.setPlace(classSession.getPlace());
            dto.setLecturer(classSession.getLecturer());
            dto.setDuration(TimeHelper.calculateDuration(classSession.getStartTime(), classSession.getEndTime()));
            dto.setTimeRange(TimeHelper.getTimeRange(classSession.getStartTime(), classSession.getEndTime()));
            dto.setQrToken(classSession.getQrToken());
            dto.setIsExpired(TimeHelper.isTimeExpiredAbsent(classSession.getEndTime()));
            classSessionResponseDTOList.add(dto);
        });
        return classSessionResponseDTOList;
    }
}
