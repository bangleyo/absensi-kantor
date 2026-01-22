package com.auratrack.engine.attendancesystem.dto.response;

import com.auratrack.engine.attendancesystem.dto.CourseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Accessors(chain = true)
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
    private Boolean hasAttended;
}
