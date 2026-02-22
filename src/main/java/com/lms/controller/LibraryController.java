package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.dto.LibraryDto;
import com.lms.entity.Library;
import com.lms.service.ILibraryService;
import com.lms.util.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/library")
public class LibraryController {

    @Autowired
    ILibraryService libraryService;

    @Operation(operationId = "createLibrary",
            summary = "Adding Library",
            description = "This rest end point is used to create one library with address")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "create and return library entity"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "address not found")
    })
    @PostMapping("/{addressId}")
    public ResponseEntity<ApiResponse<Library>> saveLibrary(
            @RequestBody LibraryDto libraryDto,
            @PathVariable int addressId) {
        return libraryService.saveLibrary(libraryDto, addressId);
    }

    @Operation(operationId = "fetchLibrary",
            summary = "fetching one library",
            description = "This rest end point fetch library using library id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "fetch library and return library entity"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "library not found")
    })
    @GetMapping("/{libraryId}")
    public ResponseEntity<ApiResponse<Library>> findLibraryById(@PathVariable int libraryId) {
        return libraryService.findLibraryById(libraryId);
    }

    @Operation(operationId = "updateLibrary",
            summary = "updating one library",
            description = "This rest end point updates library using library id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "library updated successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "library not found")
    })
    @PutMapping("/{libraryId}")
    public ResponseEntity<ApiResponse<Library>> updateLibrary(
            @PathVariable int libraryId,
            @RequestBody LibraryDto libraryDto) {
        return libraryService.updateLibrary(libraryId, libraryDto);
    }

    @Operation(operationId = "deleteLibrary",
            summary = "deleting one library",
            description = "This rest end point deletes library using library id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "library deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "library not found")
    })
    @DeleteMapping("/{libraryId}")
    public ResponseEntity<ApiResponse<String>> deleteLibrary(@PathVariable int libraryId) {
        return libraryService.deleteLibrary(libraryId);
    }

    @Operation(operationId = "addBookToLibrary",
            summary = "adding book to library",
            description = "This rest end point adds a book to a library using library id and book id")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "book added to library successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "library or book not found")
    })
    @PutMapping("/{libraryId}/{bookId}")
    public ResponseEntity<ApiResponse<Library>> addBookToLibrary(
            @PathVariable int libraryId,
            @PathVariable int bookId) {

        return libraryService.addBookToLibrary(libraryId, bookId);
    }
}