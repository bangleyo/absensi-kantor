package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.StudentDTO;
import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.dto.request.StudentRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.AttendanceDetailResponseDTO;
import com.auratrack.engine.attendancesystem.entity.Attendance;

import java.io.ByteArrayInputStream;
import java.util.List;

public interface AttendanceService {
    void submitAttendance(String username, AttendanceRequestDTO request);
    List<AttendanceDetailResponseDTO> getUserAttendance(Long classSessionId);
    ByteArrayInputStream loadExcel(Long classSessionId);
}
