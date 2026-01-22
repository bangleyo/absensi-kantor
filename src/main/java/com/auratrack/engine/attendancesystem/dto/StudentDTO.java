package com.auratrack.engine.attendancesystem.dto;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain=true)
public class StudentDTO {
    private Long id;
    private String nim;
    private String name;
    private String major;
}
