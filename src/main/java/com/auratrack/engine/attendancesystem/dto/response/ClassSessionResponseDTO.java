package com.auratrack.engine.attendancesystem.dto.response;

import com.auratrack.engine.attendancesystem.dto.CourseDTO;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClassSessionResponseDTO {
    private CourseDTO course;
    private Long id;
    private String lecturer;
    private String place;
    private String duration;
    private String timeRange;
    private String startTime;
    private String endTime;
    private Double latitude;
    private Double longitude;
    private String qrToken;
    private Boolean isExpired;
}
