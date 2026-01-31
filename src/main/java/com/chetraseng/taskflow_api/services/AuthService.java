package com.chetraseng.taskflow_api.services;

import com.chetraseng.taskflow_api.dto.requests.UserLoginRequest;
import com.chetraseng.taskflow_api.dto.requests.UserRegisterRequest;

public interface AuthService {
    void register(UserRegisterRequest userRegisterRequest);

    void login(UserLoginRequest userLoginRequest);
}
