package com.nimbus.user.exception;

import java.time.LocalDateTime;

public record ApiErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String title,
        String message,
        String path) {
}
