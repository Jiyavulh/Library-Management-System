package com.lms.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.UserDto;
import com.lms.entity.Address;
import com.lms.entity.Book;
import com.lms.entity.User;
import com.lms.exception.AddressIdNotFoundException;
import com.lms.exception.UnableToBorrowBookException;
import com.lms.exception.UnableToReturnBookException;
import com.lms.repository.AddressRepository;
import com.lms.repository.BookRepository;
import com.lms.repository.UserRepository;
import com.lms.util.ApiResponse;

@Service
public class UserService implements IUserService {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    UserRepository userRepository;

    @Autowired
    AddressRepository addressRepository;

    @Autowired
    BookRepository bookRepository;

    // CREATE USER
    @Override
    public ResponseEntity<ApiResponse<User>> saveUser(UserDto userDto, int addressId) {

        Optional<Address> optionalAddress = addressRepository.findById(addressId);

        if (optionalAddress.isPresent()) {

            Address address = optionalAddress.get();
            User user = modelMapper.map(userDto, User.class);
            user.setAddress(address);

            userRepository.save(user);

            ApiResponse<User> apiResponse = new ApiResponse<>();
            apiResponse.setData(user);
            apiResponse.setMessage("User saved successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);

        } else {
            throw new AddressIdNotFoundException("Address not found for this id");
        }
    }

    // READ USER
    @Override
    public ResponseEntity<ApiResponse<User>> findUserById(int userId) {

        Optional<User> optional = userRepository.findById(userId);
        ApiResponse<User> apiResponse = new ApiResponse<>();

        if (optional.isPresent()) {
            apiResponse.setData(optional.get());
            apiResponse.setMessage("User Found Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            apiResponse.setData(null);
            apiResponse.setMessage("User Not Found");
            apiResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
        }
    }

    // UPDATE USER
    @Override
    public ResponseEntity<ApiResponse<User>> updateUser(int userId, UserDto userDto) {

        Optional<User> optional = userRepository.findById(userId);
        ApiResponse<User> apiResponse = new ApiResponse<>();

        if (optional.isPresent()) {
            User user = optional.get();
            modelMapper.map(userDto, user);
            userRepository.save(user);

            apiResponse.setData(user);
            apiResponse.setMessage("User Updated Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            apiResponse.setData(null);
            apiResponse.setMessage("User Not Found");
            apiResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
        }
    }

    // DELETE USER
    @Override
    public ResponseEntity<ApiResponse<String>> deleteUser(int userId) {

        ApiResponse<String> apiResponse = new ApiResponse<>();

        if (userRepository.existsById(userId)) {
            userRepository.deleteById(userId);

            apiResponse.setData("Deleted");
            apiResponse.setMessage("User Deleted Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            apiResponse.setData(null);
            apiResponse.setMessage("User Not Found");
            apiResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
            return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
        }
    }

    // BORROW BOOK
    @Override
    public ResponseEntity<ApiResponse<User>> borrowBook(int userId, int bookId) {

        Optional<User> optionalUser = userRepository.findById(userId);
        Optional<Book> optionalBook = bookRepository.findById(bookId);

        if (optionalBook.isPresent() && optionalUser.isPresent()
                && !optionalBook.get().isBorrowed()) {

            Book book = optionalBook.get();
            User user = optionalUser.get();

            book.setUser(user);
            book.setBorrowed(true);

            bookRepository.save(book);

            ApiResponse<User> apiResponse = new ApiResponse<>();
            apiResponse.setData(user);
            apiResponse.setMessage("User borrowed book successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);

        } else {
            throw new UnableToBorrowBookException(
                    "bookId/userId not valid or book already borrowed");
        }
    }
    @Override
    public ResponseEntity<ApiResponse<Book>> returnBook(int bookId) {

        Optional<Book> optionalBook = bookRepository.findById(bookId);

        if (optionalBook.isPresent() && optionalBook.get().isBorrowed()) {

            Book book = optionalBook.get();

            // remove user
            book.setUser(null);

            // mark as not borrowed
            book.setBorrowed(false);

            // set return time
            book.setReturnTime(java.time.LocalDateTime.now());

            // update book
            bookRepository.save(book);

            ApiResponse<Book> apiResponse = new ApiResponse<>();
            apiResponse.setData(book);
            apiResponse.setMessage("Book returned successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);

        } else {
            throw new UnableToReturnBookException(
                    "Invalid bookId or book is not borrowed");
        }
    }
}