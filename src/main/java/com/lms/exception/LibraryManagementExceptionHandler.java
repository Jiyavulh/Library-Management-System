package com.lms.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.lms.util.ApiResponse;

@ControllerAdvice
public class LibraryManagementExceptionHandler {

    @ExceptionHandler(AddressIdNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleAddressIdNotFoundException(AddressIdNotFoundException e) {

        ApiResponse<String> apiResponse = new ApiResponse<>();
        apiResponse.setData(e.getMessage());
        apiResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
        apiResponse.setMessage("Address not found");

        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(LibraryIdNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleLibraryIdNotFoundException(LibraryIdNotFoundException e) {

        ApiResponse<String> apiResponse = new ApiResponse<>();
        apiResponse.setData(e.getMessage());
        apiResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
        apiResponse.setMessage("Library not found");

        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }
}