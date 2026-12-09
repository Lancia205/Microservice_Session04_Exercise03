package com.example.orderservice.exception;

public class ApiResponseError {

    private int status;
    private String message;

    public ApiResponseError(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
