package com.chetraseng.taskflow_api.security;

import com.chetraseng.taskflow_api.models.UserModel;
import com.chetraseng.taskflow_api.repositories.UserRepository;
import com.chetraseng.taskflow_api.services.impl.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel user = userRepository.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException(
                "User not found: "+username
        ));
        return new CustomUserDetails(user);
    }
}
