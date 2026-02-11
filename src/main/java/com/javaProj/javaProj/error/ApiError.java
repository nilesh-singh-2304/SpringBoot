package com.javaProj.javaProj.error;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiError {

    private String message;
    private HttpStatus status;
    private LocalDateTime timestamp;

    public ApiError(){this.timestamp = LocalDateTime.now();}

    public ApiError(String message, HttpStatus status, LocalDateTime timestamp) {
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }
}
