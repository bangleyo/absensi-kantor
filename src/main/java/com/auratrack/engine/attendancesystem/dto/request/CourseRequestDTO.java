package com.auratrack.engine.attendancesystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CourseRequestDTO {
    @NotBlank
    private String code;
    @NotBlank
    private String name;
}
