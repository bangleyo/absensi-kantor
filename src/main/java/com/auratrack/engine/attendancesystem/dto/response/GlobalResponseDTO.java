package com.auratrack.engine.attendancesystem.dto.response;

import lombok.Data;

@Data
public class GlobalResponseDTO<T> {
    private String status;
    private T data;
}
