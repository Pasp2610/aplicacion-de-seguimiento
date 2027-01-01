package com.example.seguimiento.exception;
import org.springframework.http.HttpStatus;

public enum Errors {
    ERROR_USER_ID_NOT_FOUND("USER_NOT_FOUND","001", HttpStatus.NOT_FOUND),
    ERRORS_ID_NOT_VALID("ID_INVALID","002",HttpStatus.BAD_REQUEST),
    ERRORS_USER_DOESNT_EXIST("USER_NOT_EXIST","003", HttpStatus.BAD_REQUEST),
    USER_HEIGHT_OR_WEIGHT_INVALID("USER_HEIGHT_OR_WEIGHT_INVALID","004",HttpStatus.BAD_REQUEST),
    ERRORS_PARAMETER_NOT_VALID("ERRORS_PARAMETER_NOT_VALID","005",HttpStatus.BAD_REQUEST),
    ERRORS_PARAMETER_RECOMENDATION_NULL("ERRORS_PARAMETER_RECOMENDATION_NULL","006",HttpStatus.NOT_FOUND);


    private final String error;
    private final String code;
    private  final HttpStatus httpStatus;

    Errors(String error, String code, HttpStatus httpStatus) {
        this.error= error;
        this.code= code;
        this.httpStatus = httpStatus;
    }

    public String getError() {
        return error;
    }

    public String getCode() {
        return code;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
