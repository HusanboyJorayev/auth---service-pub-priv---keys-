package org.example.authservice.exception;

import lombok.Getter;

@Getter
public class UserNotFoundException extends Exception {

    public UserNotFoundException(final String message) {
        super(message);
    }
}
