package com.lms.service;

import org.springframework.http.ResponseEntity;
import com.lms.dto.LibraryDto;
import com.lms.entity.Library;
import com.lms.util.ApiResponse;

public interface ILibraryService {

    ResponseEntity<ApiResponse<Library>> saveLibrary(LibraryDto libraryDto, int addressId);

    ResponseEntity<ApiResponse<Library>> findLibraryById(int libraryId);

    ResponseEntity<ApiResponse<Library>> updateLibrary(int libraryId, LibraryDto libraryDto);

    ResponseEntity<ApiResponse<String>> deleteLibrary(int libraryId);

    // ADD THIS METHOD
    ResponseEntity<ApiResponse<Library>> addBookToLibrary(int libraryId, int bookId);
}