package com.auratrack.engine.attendancesystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthenticationRequestDTO {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
