package com.auratrack.engine.attendancesystem.service;

import com.auratrack.engine.attendancesystem.dto.request.AttendanceRequestDTO;
import com.auratrack.engine.attendancesystem.entity.Attendance;

public interface AttendanceService {
    Attendance submitAttendance(String username, AttendanceRequestDTO request);
}
