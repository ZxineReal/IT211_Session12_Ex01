package com.example.session12_ex01.service.impl;

import com.example.session12_ex01.exception.NotFoundException;
import com.example.session12_ex01.model.dto.BookCreateDto;
import com.example.session12_ex01.model.entity.Book;
import com.example.session12_ex01.repository.IBookRepository;
import com.example.session12_ex01.service.IBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements IBookService {
    private final IBookRepository bookRepository;

    @Override
    public ResponseEntity<?> getAllBooks() {
        return new  ResponseEntity<>(bookRepository.findAll(), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> getBookById(Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            return new ResponseEntity<>("Không tìm thấy sách có id " + id ,HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(book, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> createBook(BookCreateDto bookCreateDto) {
        try {
            Book newBook = Book.builder().
                    title(bookCreateDto.getTitle()).
                    author(bookCreateDto.getAuthor()).
                    price(bookCreateDto.getPrice()).
                    build();
            return new ResponseEntity<>(bookRepository.save(newBook), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public Book findBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new NotFoundException("Sách không tồn tại"));
    }

    @Override
    public ResponseEntity<?> updateBook(Long id, BookCreateDto bookCreateDto) {
        Book oldBook = findBookById(id);
        oldBook.setTitle(bookCreateDto.getTitle());
        oldBook.setAuthor(bookCreateDto.getAuthor());
        oldBook.setPrice(bookCreateDto.getPrice());
        Book newBook = bookRepository.save(oldBook);
        return new ResponseEntity<>(newBook, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> deleteBook(Long id) {
        Book book = findBookById(id);
        bookRepository.delete(book);
        return new  ResponseEntity<>(book, HttpStatus.NO_CONTENT);
    }
}
