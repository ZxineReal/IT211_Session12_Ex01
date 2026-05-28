package com.example.session12_ex01.service;

import com.example.session12_ex01.model.dto.BookCreateDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

public interface IBookService {
    ResponseEntity<?> getAllBooks();
    ResponseEntity<?> getBookById(Long id);
    ResponseEntity<?> createBook(BookCreateDto bookCreateDto);
    ResponseEntity<?> updateBook(Long id, BookCreateDto bookCreateDto);
    ResponseEntity<?> deleteBook(Long id);
}
