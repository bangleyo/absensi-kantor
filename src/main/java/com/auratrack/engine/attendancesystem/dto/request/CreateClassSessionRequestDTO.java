package com.auratrack.engine.attendancesystem.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateClassSessionRequestDTO {
    @NotNull
    private Long courseId;

    @NotNull(message = "Start time required")
    private LocalDateTime startTime;

    @NotNull(message = "End time required")
    @FutureOrPresent(message = "End time must be in future or present")
    private LocalDateTime endTime;

    @NotNull(message = "Latitude required")
    private Double latitude;

    @NotNull(message = "Longitude required")
    private Double longitude;

    private String lecturer;
    private String place;
}
