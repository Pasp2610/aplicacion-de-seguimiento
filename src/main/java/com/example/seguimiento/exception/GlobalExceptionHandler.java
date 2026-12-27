package com.example.seguimiento.exception;

import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ApiException.class)
    public ProblemDetail handlerApiException(ApiException ex){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                ex.getError().getHttpStatus(),
                ex.getMessage()
        );
        problemDetail.setProperty("code",ex.getError().getCode());
        return problemDetail;


    }

}
