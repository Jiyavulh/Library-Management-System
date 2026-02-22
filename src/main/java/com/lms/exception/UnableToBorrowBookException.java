package com.lms.exception;

public class UnableToBorrowBookException extends RuntimeException {

    public UnableToBorrowBookException(String message) {
        super(message);
    }
}