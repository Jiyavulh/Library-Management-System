package com.lms.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.lms.dto.LibraryDto;
import com.lms.entity.Address;
import com.lms.entity.Book;
import com.lms.entity.Library;
import com.lms.exception.AddressIdNotFoundException;
import com.lms.exception.BookUnableToAddToLibraryException;
import com.lms.exception.LibraryIdNotFoundException;
import com.lms.repository.AddressRepository;
import com.lms.repository.BookRepository;
import com.lms.repository.LibraryRepository;
import com.lms.util.ApiResponse;

@Service
public class LibraryService implements ILibraryService {

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    LibraryRepository libraryRepository;

    @Autowired
    AddressRepository addressRepository;

    @Autowired
    BookRepository bookRepository;

    // CREATE LIBRARY
    @Override
    public ResponseEntity<ApiResponse<Library>> saveLibrary(LibraryDto libraryDto, int addressId) {

        Optional<Address> optionalAddress = addressRepository.findById(addressId);

        if (optionalAddress.isPresent()) {

            Address address = optionalAddress.get();
            Library library = modelMapper.map(libraryDto, Library.class);
            library.setAddress(address);

            libraryRepository.save(library);

            ApiResponse<Library> apiResponse = new ApiResponse<>();
            apiResponse.setData(library);
            apiResponse.setMessage("Library saved successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);

        } else {
            throw new AddressIdNotFoundException("Address not found for this id");
        }
    }

    // READ BY ID
    @Override
    public ResponseEntity<ApiResponse<Library>> findLibraryById(int libraryId) {

        Optional<Library> optional = libraryRepository.findById(libraryId);
        ApiResponse<Library> apiResponse = new ApiResponse<>();

        if (optional.isPresent()) {
            apiResponse.setData(optional.get());
            apiResponse.setMessage("Library Found Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            throw new LibraryIdNotFoundException("Library not found for this id");
        }
    }

    // UPDATE
    @Override
    public ResponseEntity<ApiResponse<Library>> updateLibrary(int libraryId, LibraryDto libraryDto) {

        Optional<Library> optional = libraryRepository.findById(libraryId);
        ApiResponse<Library> apiResponse = new ApiResponse<>();

        if (optional.isPresent()) {
            Library library = optional.get();
            modelMapper.map(libraryDto, library);
            libraryRepository.save(library);

            apiResponse.setData(library);
            apiResponse.setMessage("Library Updated Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            throw new LibraryIdNotFoundException("Library not found for this id");
        }
    }

    // DELETE
    @Override
    public ResponseEntity<ApiResponse<String>> deleteLibrary(int libraryId) {

        ApiResponse<String> apiResponse = new ApiResponse<>();

        if (libraryRepository.existsById(libraryId)) {
            libraryRepository.deleteById(libraryId);

            apiResponse.setData("Deleted");
            apiResponse.setMessage("Library Deleted Successfully");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);
        } else {
            throw new LibraryIdNotFoundException("Library not found for this id");
        }
    }

    // ADD BOOK TO LIBRARY
    public ResponseEntity<ApiResponse<Library>> addBookToLibrary(int libraryId, int bookId) {

        Optional<Library> optionalLibrary = libraryRepository.findById(libraryId);
        Optional<Book> optionalBook = bookRepository.findById(bookId);

        if (optionalLibrary.isPresent() && optionalBook.isPresent()) {

            Library library = optionalLibrary.get();
            Book book = optionalBook.get();

            List<Book> bookList = library.getBook();

            if (bookList == null) {
                bookList = new ArrayList<>();
            }

            // add book
            bookList.add(book);

            // set back
            library.setBook(bookList);

            // save library
            Library updatedLibrary = libraryRepository.save(library);

            ApiResponse<Library> apiResponse = new ApiResponse<>();
            apiResponse.setData(updatedLibrary);
            apiResponse.setMessage("Book added to library");
            apiResponse.setStatusCode(HttpStatus.OK.value());

            return new ResponseEntity<>(apiResponse, HttpStatus.OK);

        } else {
            throw new BookUnableToAddToLibraryException("Unable to add book to library");
        }
    }
}