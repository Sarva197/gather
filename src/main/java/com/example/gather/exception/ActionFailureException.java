package com.example.gather.exception;

public class ActionFailureException extends RuntimeException {

    private final String message;
    private final int statusCode;

    public ActionFailureException(String message, int statusCode) {
        super(message);
        this.message = message;
        this.statusCode = statusCode;
    }

    public String getMessage() {
        return this.message;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
