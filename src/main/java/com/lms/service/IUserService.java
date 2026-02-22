package com.lms.service;


import org.springframework.http.ResponseEntity;
import com.lms.dto.UserDto;
import com.lms.entity.Book;
import com.lms.entity.User;
import com.lms.util.ApiResponse;

public interface IUserService {

    ResponseEntity<ApiResponse<User>> saveUser(UserDto userDto, int addressId);

    ResponseEntity<ApiResponse<User>> findUserById(int userId);

    ResponseEntity<ApiResponse<User>> updateUser(int userId, UserDto userDto);

    ResponseEntity<ApiResponse<String>> deleteUser(int userId);

    // borrow book
    ResponseEntity<ApiResponse<User>> borrowBook(int userId, int bookId);
    
    ResponseEntity<ApiResponse<Book>> returnBook(int bookId);
}