package com.rookies3.MySpringbootLab.hw2.exception;

public class ErrorObject extends RuntimeException {
    private int status;
    private String message;

    public ErrorObject(int status, String message) {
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
