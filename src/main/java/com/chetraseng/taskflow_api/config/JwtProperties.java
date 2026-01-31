package com.chetraseng.taskflow_api.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "jwt")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class JwtProperties {
    @NotBlank
    private String secret;

    @Min(60000)
    private long expiration = 86400000;

    @Min(60000)
    private long refreshExpiration = 604800000;
}
