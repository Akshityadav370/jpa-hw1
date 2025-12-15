package com.learn_jpa.homework1.controller;

import com.learn_jpa.homework1.dto.book.BookDto;
import com.learn_jpa.homework1.dto.book.BookRequestBody;
import com.learn_jpa.homework1.dto.book.BookResponseDto;
import com.learn_jpa.homework1.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/book")
public class BookController {

    private final BookService bookService;

    @GetMapping("/all")
    public ResponseEntity<BookResponseDto> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PostMapping
    public ResponseEntity<BookDto> createNewBook(@RequestBody BookRequestBody bookRequest) {
        return bookService.createBook(bookRequest);
    }
}
