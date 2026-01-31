package com.chetraseng.taskflow_api.dto.responses;

public record AuthResponse(
        String token,
        String refreshToken,
        String type,
        long expiresIn
) {

}
