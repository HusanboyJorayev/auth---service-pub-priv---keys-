package org.example.authservice.exception;

import lombok.Getter;

@Getter
public class TokenNotValidException extends Exception {

    public TokenNotValidException(String msg) {
        super(msg);
    }
}
