package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.StudentDTO;
import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.dto.request.StudentRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.AttendanceDetailResponseDTO;
import com.auratrack.engine.attendancesystem.dto.response.AttendanceHistoryResponseDTO;
import com.auratrack.engine.attendancesystem.entity.Attendance;
import com.auratrack.engine.attendancesystem.entity.DailyAttendance;

import java.io.ByteArrayInputStream;
import java.util.List;

public interface AttendanceService {
//    void submitAttendance(String username, AttendanceRequestDTO request);
//    List<AttendanceDetailResponseDTO> getUserAttendance(Long classSessionId);
    ByteArrayInputStream loadExcel(String employeeCode, String filterType, String dateStr, Integer month, Integer year);
    String clockIn(String employeeCode, AttendanceRequestDTO request);
    String clockOut(String employeeCode, AttendanceRequestDTO request);
    List<AttendanceHistoryResponseDTO> getAttendanceHistory(String employeeCode, String filterType, String dateStr, Integer month, Integer year);
}
