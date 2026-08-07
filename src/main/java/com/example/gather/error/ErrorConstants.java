package com.example.gather.error;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorConstants {
    USER_NOT_FOUND("Customer not found", HttpStatus.NOT_FOUND.value()),
    USER_ALREADY_EXITS("Customer already exits", HttpStatus.BAD_REQUEST.value()),
    INTERNAL_SERVER_ERROR("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR.value()),
    ORDER_NOT_FOUND("Order not found", HttpStatus.NOT_FOUND.value()),
    INVALID_CREDENTIALS("Invalid Credentials", HttpStatus.UNAUTHORIZED.value()),
    ;

    private final String message;
    private final int statusCode;
    ErrorConstants(String message, int statusCode) {
        this.message = message;
        this.statusCode = statusCode;
    }

}
