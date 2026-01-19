package com.auratrack.engine.attendancesystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentRequestDTO {
    @NotBlank
    private String username;
    @NotBlank
    private String nim;
    @NotBlank
    private String name;
}
