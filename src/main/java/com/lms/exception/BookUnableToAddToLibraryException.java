package com.lms.exception;

public class BookUnableToAddToLibraryException extends RuntimeException {

    public BookUnableToAddToLibraryException(String message) {
        super(message);
    }
}