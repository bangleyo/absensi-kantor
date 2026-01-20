package com.auratrack.engine.attendancesystem.dto;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain=true)
public class CourseDTO {
    private Long id;
    private String code;
    private String name;
}
