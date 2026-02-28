package org.example.authservice.exception;

import lombok.Getter;

@Getter
public class AlreadyExistException extends Exception {

    public AlreadyExistException(String message) {
        super(message);
    }
}
