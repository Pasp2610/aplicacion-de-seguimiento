package com.example.seguimiento.model;

public enum Errors {
    ERROR_USER_ID_NOT_FOUND("user not found ","001");
    private final String error;
    private final String code;

    Errors(String error, String code) {
        this.error= error;
        this.code= code;
    }

    public String getError() {
        return error;
    }

    public String getCode() {
        return code;
    }
}
