package com.example.seguimiento.exception;

public class ApiException extends RuntimeException {

    private final Errors error;

    public ApiException(Errors error) {
        super(error.getError());
        this.error = error;
    }

    public Errors getError() {
        return error;
    }
}
