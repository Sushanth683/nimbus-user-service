package com.nimbus.user.user.dto;

import java.time.LocalDateTime;

public record UserResponse(
        String id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDateTime createdAt) {
}
