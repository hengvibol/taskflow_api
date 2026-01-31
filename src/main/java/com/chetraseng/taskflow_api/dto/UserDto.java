package com.chetraseng.taskflow_api.dto;

public record UserDto(
        Long id,
        String email,
        String firstName,
        String lastName,
        String role
) {
}
