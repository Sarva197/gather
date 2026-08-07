package com.example.gather.exception;

import lombok.Getter;

@Getter
public class CustomAuthenticationException extends RuntimeException {

    final private int statusCode;

    public CustomAuthenticationException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

}
