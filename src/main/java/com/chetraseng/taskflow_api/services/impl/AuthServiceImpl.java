package com.chetraseng.taskflow_api.services.impl;

import com.chetraseng.taskflow_api.dto.requests.UserLoginRequest;
import com.chetraseng.taskflow_api.dto.requests.UserRegisterRequest;
import com.chetraseng.taskflow_api.models.UserModel;
import com.chetraseng.taskflow_api.repositories.UserRepository;
import com.chetraseng.taskflow_api.services.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationProvider authenticationProvider;


    @Transactional
    @Override
    public void register(UserRegisterRequest request) {

        if (userRepository.existsByEmail(request.email())){
            throw new RuntimeException("Email already exists");
        }

        UserModel userModel = new UserModel();
        userModel.setFirstName(request.firstName());
        userModel.setLastName(request.firstName());
        userModel.setEmail(request.email());
        userModel.setPassword(passwordEncoder.encode(request.password()));
        userRepository.save(userModel);
    }

    @Override
    public void login(UserLoginRequest request) {
        if (!userRepository.existsByEmail(request.email())){
            throw new RuntimeException("Email or password not match");
        }

        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(request.email(),request.password());
            authenticationProvider.authenticate(authenticationToken);

    }
}
