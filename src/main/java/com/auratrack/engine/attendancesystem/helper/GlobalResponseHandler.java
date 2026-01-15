package com.auratrack.engine.attendancesystem.helper;

import com.auratrack.engine.attendancesystem.dto.response.ErrorResponseDTO;
import com.auratrack.engine.attendancesystem.dto.response.GlobalResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

public class GlobalResponseHandler {
    public static <T> ResponseEntity<GlobalResponseDTO<T>> buildSuccessResponse(T data, HttpStatus httpStatus, Map<String, Object> additionalInfo) {
        if (additionalInfo != null && !additionalInfo.isEmpty()) {
            if (data instanceof Map) { // Check if data is already a Map
                ((Map<String, Object>) data).putAll(additionalInfo);
            } else {
                // If data is not a Map, you might need to create a wrapper object
                Map<String, Object> wrappedData = new HashMap<>();
                wrappedData.put("originalData", data);
                wrappedData.putAll(additionalInfo);
                data = (T) wrappedData; // Cast back to the original type (may need a type-safe approach)
            }
        }

        GlobalResponseDTO<T> response = new GlobalResponseDTO<>();
        response.setStatus("success");
        response.setData(data);
        return new ResponseEntity<>(response, httpStatus);
    }

    public static <T> ResponseEntity<GlobalResponseDTO<T>> buildSuccessResponse(T data, HttpStatus httpStatus) {
        return buildSuccessResponse(data, httpStatus, null);
    }

    public static ResponseEntity<GlobalResponseDTO<Map<String, Object>>> buildErrorResponse(ErrorResponseDTO message, HttpStatus httpStatus, Map<String, Object> additionalInfo) {
        Map<String, Object> errorData = new HashMap<>();
        errorData.put("error", message.getError());
        errorData.put("message", message.getMessage());

        if (additionalInfo != null && !additionalInfo.isEmpty()) {
            errorData.putAll(additionalInfo);
        }

        GlobalResponseDTO<Map<String, Object>> response = new GlobalResponseDTO<>();
        response.setStatus("error");
        response.setData(errorData);
        return new ResponseEntity<>(response, httpStatus);
    }

    public static ResponseEntity<GlobalResponseDTO<Map<String, Object>>> buildErrorResponse(ErrorResponseDTO message, HttpStatus httpStatus) {
        return buildErrorResponse(message, httpStatus, null);
    }
}
