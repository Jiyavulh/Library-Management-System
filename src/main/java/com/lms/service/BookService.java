package com.lms.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.BookDto;
import com.lms.entity.Book;
import com.lms.repository.BookRepository;
import com.lms.util.ApiResponse;

@Service
public class BookService implements IBookService {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    BookRepository bookRepository;

    
    @Override
    public ResponseEntity<ApiResponse<Book>> saveBook(BookDto bookDto) {

        Book book = modelMapper.map(bookDto, Book.class);
        bookRepository.save(book);

        ApiResponse<Book> apiResponse = new ApiResponse<>();
        apiResponse.setData(book);
        apiResponse.setMessage("Book saved successfully");
        apiResponse.setStatusCode(HttpStatus.OK.value());

        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }
}