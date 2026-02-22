package com.lms.service;

import org.springframework.http.ResponseEntity;
import com.lms.dto.BookDto;
import com.lms.entity.Book;
import com.lms.util.ApiResponse;

public interface IBookService {

    ResponseEntity<ApiResponse<Book>> saveBook(BookDto bookDto);
}