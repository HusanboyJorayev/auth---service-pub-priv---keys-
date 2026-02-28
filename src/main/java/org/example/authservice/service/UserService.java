package org.example.authservice.service;

import org.example.authservice.exception.AlreadyExistException;
import org.example.authservice.exception.UserNotFoundException;
import org.example.authservice.model.req.LoginReq;
import org.example.authservice.model.res.GlobalResponse;
import org.springframework.security.core.userdetails.UserDetailsService;


public interface UserService extends UserDetailsService {

    GlobalResponse findByUsername(String username) throws UserNotFoundException;

    GlobalResponse login(LoginReq req) throws AlreadyExistException;

}
