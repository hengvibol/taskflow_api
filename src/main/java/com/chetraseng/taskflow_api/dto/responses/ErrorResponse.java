package com.chetraseng.taskflow_api.dto.responses;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorResponse {
    private String name;
    private String message;
}