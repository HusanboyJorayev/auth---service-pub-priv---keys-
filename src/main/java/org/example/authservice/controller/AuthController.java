package org.example.authservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.authservice.exception.AlreadyExistException;
import org.example.authservice.exception.UserNotFoundException;
import org.example.authservice.model.req.LoginReq;
import org.example.authservice.model.res.GlobalResponse;
import org.example.authservice.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;


    @GetMapping("/find-by-username")
    public GlobalResponse getByUsername(@RequestParam("username") String username) {
        try {
            return userService.findByUsername(username);
        } catch (UserNotFoundException e) {
            return GlobalResponse.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    public GlobalResponse login(@RequestBody LoginReq req) {
        try {
            return userService.login(req);
        } catch (AlreadyExistException e) {
            return GlobalResponse.error(e.getMessage());
        }
    }
}
