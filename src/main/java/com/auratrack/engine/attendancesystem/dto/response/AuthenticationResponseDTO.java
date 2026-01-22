package com.auratrack.engine.attendancesystem.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthenticationResponseDTO {
    private String token;
    private String role;
    private String username;
    private String name;
    private String nim;
    private String major;
}
