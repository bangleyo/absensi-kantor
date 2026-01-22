package com.auratrack.engine.attendancesystem.dto;

import java.time.LocalDateTime;

public interface StudentSessionDTO {
    Long getId();
    String getCourseName();
    String getLecturer();
    String getPlace();
    LocalDateTime getStartTime();
    LocalDateTime getEndTime();
    // Ini adalah property boolean yang kita cari
    Integer getIsAttended();
}