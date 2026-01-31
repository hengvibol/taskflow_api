package com.chetraseng.taskflow_api.controllers;

import com.chetraseng.taskflow_api.dto.requests.UserLoginRequest;
import com.chetraseng.taskflow_api.dto.requests.UserRegisterRequest;
import com.chetraseng.taskflow_api.services.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping(AuthController.BASE_URL)
public class AuthController {
    public static final String BASE_URL = "/api/v1/auth";
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Validated @RequestBody UserRegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok(null);
    }

    @PostMapping("/login")
    public ResponseEntity<Void> login(@Validated @RequestBody UserLoginRequest request) {
        authService.login(request);
        return ResponseEntity.ok(null);
    }

}
