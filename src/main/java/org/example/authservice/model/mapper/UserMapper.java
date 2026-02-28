package org.example.authservice.model.mapper;

import lombok.RequiredArgsConstructor;
import org.example.authservice.model.entity.User;
import org.example.authservice.model.enums.UserRole;
import org.example.authservice.model.req.LoginReq;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserMapper {

    private final PasswordEncoder passwordEncoder;

    public User login(LoginReq req) {

        return User.builder()
                .username(req.getUsername())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(UserRole.USER)
                .build();

    }
}
