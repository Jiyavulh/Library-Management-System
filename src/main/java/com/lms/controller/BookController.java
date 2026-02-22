package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.dto.BookDto;
import com.lms.entity.Book;
import com.lms.service.IBookService;
import com.lms.util.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    IBookService bookService;

    @Operation(operationId = "createBook",
            summary = "Adding Book",
            description = "This rest end point is used to create one book")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "create and return book entity")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<Book>> saveBook(@RequestBody BookDto bookDto) {
        return bookService.saveBook(bookDto);
    }
}