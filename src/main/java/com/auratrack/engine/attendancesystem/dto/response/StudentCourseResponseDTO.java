package com.auratrack.engine.attendancesystem.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentCourseResponseDTO {
    private Long id;
    private String code;
    private String name;
    private String enrolledAt;
}
