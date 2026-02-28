package org.example.authservice.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.authservice.model.res.GlobalResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(UserNotFoundException.class)
    public GlobalResponse userNotFound(UserNotFoundException e) {
        return GlobalResponse.exception(e, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public GlobalResponse authenticationException(UsernameNotFoundException e) {
        return GlobalResponse.exception(e, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TokenNotValidException.class)
    public GlobalResponse tokenNotValidException(TokenNotValidException e) {
        return GlobalResponse.exception(e, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public GlobalResponse argumentNotValidException(MethodArgumentNotValidException e) {

        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach(error -> {
            errors.put(error.getObjectName(), error.getDefaultMessage());
        });

        return GlobalResponse.error(HttpStatus.BAD_REQUEST, errors);
    }

    @ExceptionHandler(SecurityException.class)
    public GlobalResponse handleSecurityExceptions(SecurityException ex, HttpServletRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.UNAUTHORIZED.value());
        body.put("error", "Unauthorized");
        body.put("message", ex.getMessage());
        body.put("path", request.getRequestURI());

        return GlobalResponse.error(HttpStatus.UNAUTHORIZED, body);
    }

    // Qo‘shimcha 403 yoki custom exceptions
    @ExceptionHandler(AccessDeniedException.class)
    public GlobalResponse handleAccessDenied(AccessDeniedException ex, HttpServletRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.FORBIDDEN.value());
        body.put("error", "Forbidden");
        body.put("message", ex.getMessage());
        body.put("path", request.getRequestURI());

        return GlobalResponse.error(HttpStatus.FORBIDDEN, body);
    }
}
