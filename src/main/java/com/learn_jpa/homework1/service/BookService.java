package com.learn_jpa.homework1.service;

import com.learn_jpa.homework1.dto.book.*;
import com.learn_jpa.homework1.entity.Author;
import com.learn_jpa.homework1.entity.Book;
import com.learn_jpa.homework1.repository.AuthorRepository;
import com.learn_jpa.homework1.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    public ResponseEntity<BookResponseDto> getAllBooks() {
        List<Book> books = bookRepository.findAllWithAuthors();

        List<BookDto> bookDtos = books.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(new BookResponseDto(bookDtos));
    }

    public ResponseEntity<BookDto> getBookById(Long id) {
        Book book = bookRepository.findByIdWithAuthors(id);

        BookDto bookDto = this.convertToDto(book);

        return ResponseEntity.ok(bookDto);
    }

    public ResponseEntity<BookDto> createBook(BookRequestBody bookRequest) {
        validateBookRequest(bookRequest);

        Book book = modelMapper.map(bookRequest, Book.class);

        if (bookRequest.authorIds() != null && !bookRequest.authorIds().isEmpty()) {
            Set<Author> authors = fetchAuthors(bookRequest.authorIds());
            book.setAuthors(authors);
        }

        Book savedBook = bookRepository.save(book);

        Book bookWithAuthors = bookRepository.findByIdWithAuthors(savedBook.getId());

        BookDto bookDto = convertToDto(bookWithAuthors);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookDto);
    }

    public ResponseEntity<BookDto> updateBook(Long id, BookUpdateRequest updateRequest) {
        // 1. Find existing book
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        // 2. Validate ISBN uniqueness (if changed)
        if (!existingBook.getIsbn().equals(updateRequest.isbn()) &&
                bookRepository.existsByIsbnAndIdNot(updateRequest.isbn(), id)) {
            throw new RuntimeException("ISBN already exists for another book");
        }

        // 3. Update basic fields
        existingBook.setTitle(updateRequest.title());
        existingBook.setIsbn(updateRequest.isbn());
        existingBook.setPublishedDate(updateRequest.publishedDate());

        // 4. Update authors if provided
        if (updateRequest.authorIds() != null) {
            Set<Author> authors = fetchAuthors(updateRequest.authorIds());
            existingBook.setAuthors(authors);
        }

        // 5. Save
        Book updatedBook = bookRepository.save(existingBook);

        // 6. Fetch with authors
        Book bookWithAuthors = bookRepository.findByIdWithAuthors(updatedBook.getId());

        // 7. Convert to DTO
        BookDto bookDto = convertToDto(bookWithAuthors);

        return ResponseEntity.ok(bookDto);
    }

    public ResponseEntity<BookDto> patchBook(Long id, BookPatchRequest patchRequest) {
        // 1. Find existing book
        Book existingBook = bookRepository.findByIdWithAuthors(id);
//                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        // 2. Apply partial updates (update only non-null fields)
        if (patchRequest.title() != null) {
            existingBook.setTitle(patchRequest.title());
        }

        if (patchRequest.isbn() != null && !patchRequest.isbn().equals(existingBook.getIsbn())) {
            // Validate ISBN uniqueness if changed
            if (bookRepository.existsByIsbnAndIdNot(patchRequest.isbn(), id)) {
                throw new RuntimeException("ISBN already exists for another book");
            }
            existingBook.setIsbn(patchRequest.isbn());
        }

        if (patchRequest.publishedDate() != null) {
            existingBook.setPublishedDate(patchRequest.publishedDate());
        }

        // 3. Update authors if provided (null means don't change, empty list means remove all)
        if (patchRequest.authorIds() != null) {
            if (patchRequest.authorIds().isEmpty()) {
                existingBook.setAuthors(new HashSet<>()); // Remove all authors
            } else {
                Set<Author> authors = fetchAuthors(patchRequest.authorIds());
                existingBook.setAuthors(authors);
            }
        }

        // 4. Save
        Book updatedBook = bookRepository.save(existingBook);

        // 5. Fetch with authors again (to ensure fresh data)
        Book bookWithAuthors = bookRepository.findByIdWithAuthors(updatedBook.getId());

        // 6. Convert to DTO
        BookDto bookDto = convertToDto(bookWithAuthors);

        return ResponseEntity.ok(bookDto);
    }

    private Set<Author> fetchAuthors(List<Long> authorIds) {
        if (authorIds == null || authorIds.isEmpty()) {
            return new HashSet<>();
        }

        Set<Author> authors = authorRepository.findAllById(authorIds)
                .stream()
                .collect(Collectors.toSet());

        if (authors.size() != authorIds.size()) {
            List<Long> missingIds = authorIds.stream()
                    .filter(id -> authors.stream().noneMatch(a -> a.getId().equals(id)))
                    .collect(Collectors.toList());
            throw new RuntimeException("Authors not found: " + missingIds);
        }

        return authors;
    }

    private void validateBookRequest(BookRequestBody request) {
        if (bookRepository.existsByIsbn(request.isbn())) {
            throw new RuntimeException("ISBN already exists");
        }
    }

    private BookDto convertToDto(Book book) {
        BookDto bookDto = modelMapper.map(book, BookDto.class);

        List<AuthorsOfBookDto> authorDtos = book.getAuthors().stream()
                .map(author -> modelMapper.map(author, AuthorsOfBookDto.class))
                .collect(Collectors.toList());

        return new BookDto(
                bookDto.id(),
                bookDto.title(),
                bookDto.isbn(),
                bookDto.publishedDate(),
                authorDtos
        );
    }
}
