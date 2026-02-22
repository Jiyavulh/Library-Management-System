package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.dto.UserDto;
import com.lms.entity.Book;
import com.lms.entity.User;
import com.lms.service.IUserService;
import com.lms.util.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    IUserService userService;

    @Operation(operationId = "createUser",
            summary = "Adding User",
            description = "This rest end point is used to create one user with address")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "create and return user entity"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "address not found")
    })
    @PostMapping("/{addressId}")
    public ResponseEntity<ApiResponse<User>> saveUser(
            @Valid @RequestBody UserDto userDto,
            @PathVariable int addressId) {
        return userService.saveUser(userDto, addressId);
    }

    @Operation(operationId = "fetchUser",
            summary = "fetching one user",
            description = "This rest end point fetch user using user id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "fetch user and return user entity"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "user not found")
    })
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<User>> findUserById(@PathVariable int userId) {
        return userService.findUserById(userId);
    }

    @Operation(operationId = "updateUser",
            summary = "updating one user",
            description = "This rest end point updates user using user id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "user updated successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "user not found")
    })
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<User>> updateUser(
            @PathVariable int userId,
            @RequestBody UserDto userDto) {
        return userService.updateUser(userId, userDto);
    }

    @Operation(operationId = "deleteUser",
            summary = "deleting one user",
            description = "This rest end point deletes user using user id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "user deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "user not found")
    })
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable int userId) {
        return userService.deleteUser(userId);
    }

    @Operation(operationId = "borrowBook",
            summary = "user borrows a book",
            description = "This rest end point allows a user to borrow a book using user id and book id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "book borrowed successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "user or book not found")
    })
    @PutMapping("/borrow/{userId}/{bookId}")
    public ResponseEntity<ApiResponse<User>> borrowBook(
            @PathVariable int userId,
            @PathVariable int bookId) {

        return userService.borrowBook(userId, bookId);
    }

    @Operation(operationId = "returnBook",
            summary = "returning a book",
            description = "This rest end point allows returning a borrowed book using book id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "book returned successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "book not found")
    })
    @PutMapping("/return/{bookId}")
    public ResponseEntity<ApiResponse<Book>> returnBook(
            @PathVariable int bookId) {

        return userService.returnBook(bookId);
    }
}