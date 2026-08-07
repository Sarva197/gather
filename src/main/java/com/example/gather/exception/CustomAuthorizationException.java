package com.example.gather.exception;

import lombok.Getter;

@Getter
public class CustomAuthorizationException extends RuntimeException {

    final private int statusCode;

    public CustomAuthorizationException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

}

