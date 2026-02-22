package com.lms.exception;

public class UnableToReturnBookException extends RuntimeException {

    public UnableToReturnBookException(String message) {
        super(message);
    }
}