package org.example.authservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.authservice.exception.AlreadyExistException;
import org.example.authservice.exception.UserNotFoundException;
import org.example.authservice.jwt.JwtService;
import org.example.authservice.model.entity.User;
import org.example.authservice.model.mapper.UserMapper;
import org.example.authservice.model.req.LoginReq;
import org.example.authservice.model.res.GlobalResponse;
import org.example.authservice.repository.UserRepository;
import org.example.authservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final JwtService jwtService;


    @Override
    public GlobalResponse findByUsername(String username) throws UserNotFoundException {
        User user = findUserByUsername(username);
        return GlobalResponse.success(HttpStatus.OK, user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username).
                orElseThrow(() -> new UsernameNotFoundException(username));
    }

    public User findUserByUsername(String username) throws UserNotFoundException {
        return userRepository.findByUsername(username).
                orElseThrow(() -> new UserNotFoundException(username));
    }

    @Override
    public GlobalResponse login(LoginReq req) throws AlreadyExistException {
        if (this.existsByUsername(req.getUsername())) {
            throw new AlreadyExistException("User already exist");
        }
        User user = userMapper.login(req);
        user = userRepository.save(user);

        String token = jwtService.generateToken(user);

        return GlobalResponse.success(HttpStatus.OK, token);
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}
