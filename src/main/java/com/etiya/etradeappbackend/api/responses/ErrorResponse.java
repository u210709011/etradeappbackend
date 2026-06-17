package com.etiya.etradeappbackend.api.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * ErrorResponse - Hata yanıt yapısı
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    @JsonProperty("success")
    @Builder.Default
    private boolean success = false;

    @JsonProperty("message")
    private String message;

    @JsonProperty("errorCode")
    private String errorCode;

    @JsonProperty("details")
    private String details;

    @JsonProperty("timestamp")
    private LocalDateTime timestamp;

    @JsonProperty("statusCode")
    private int statusCode;

    @JsonProperty("path")
    private String path;

    public static ErrorResponse of(String message, String errorCode, int statusCode, String path) {
        return ErrorResponse.builder()
                .success(false)
                .message(message)
                .errorCode(errorCode)
                .timestamp(LocalDateTime.now())
                .statusCode(statusCode)
                .path(path)
                .build();
    }

    public static ErrorResponse of(String message, String errorCode, String details, int statusCode, String path) {
        return ErrorResponse.builder()
                .success(false)
                .message(message)
                .errorCode(errorCode)
                .details(details)
                .timestamp(LocalDateTime.now())
                .statusCode(statusCode)
                .path(path)
                .build();
    }
}
