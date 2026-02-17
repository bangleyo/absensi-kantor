package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.dto.response.AttendanceHistoryResponseDTO;

import java.io.ByteArrayInputStream;
import java.util.List;

public interface AttendanceService {
    ByteArrayInputStream loadExcel(String employeeCode, String filterType, String dateStr, Integer month, Integer year);
    String clockIn(String employeeCode, AttendanceRequestDTO request);
    String clockOut(String employeeCode, AttendanceRequestDTO request);
    List<AttendanceHistoryResponseDTO> getAttendanceHistory(String employeeCode, String filterType, String dateStr, Integer month, Integer year);
}
