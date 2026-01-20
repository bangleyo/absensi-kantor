package com.auratrack.engine.attendancesystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentCourseCreateRequestDTO {
    @NotBlank
    private String nim;
    @NotBlank
    private String courseId;
}
