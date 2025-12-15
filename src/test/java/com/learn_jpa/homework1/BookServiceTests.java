package com.learn_jpa.homework1;

import com.learn_jpa.homework1.dto.book.*;
import com.learn_jpa.homework1.entity.Author;
import com.learn_jpa.homework1.repository.AuthorRepository;
import com.learn_jpa.homework1.repository.BookRepository;
import com.learn_jpa.homework1.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
class BookServiceTests {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void testCreateBook() {
        System.out.println("\n=== Testing Create Book ===");

        // Create authors
        Author author1 = new Author();
        author1.setName("J.K. Rowling");
        author1.setBio("Harry Potter author");
        author1 = authorRepository.save(author1);
        System.out.println("Created Author 1: " + author1.getName());

        Author author2 = new Author();
        author2.setName("Stephen King");
        author2.setBio("Horror master");
        author2 = authorRepository.save(author2);
        System.out.println("Created Author 2: " + author2.getName());

        // Create book request
        BookRequestBody request = new BookRequestBody(
                "Harry Potter and the Sorcerer's Stone",
                "978-0439708180",
                LocalDate.of(1997, 6, 26),
                List.of(author1.getId(), author2.getId())
        );

        System.out.println("\nCalling createBook with:");
        System.out.println("- Title: " + request.title());
        System.out.println("- ISBN: " + request.isbn());
        System.out.println("- Published Date: " + request.publishedDate());
        System.out.println("- Author IDs: " + request.authorIds());

        // Call service
        ResponseEntity<BookDto> response = bookService.createBook(request);

        // Print results
        System.out.println("\nResponse Status: " + response.getStatusCode());
        BookDto createdBook = response.getBody();
        System.out.println("Created Book:");
        System.out.println("- ID: " + createdBook.id());
        System.out.println("- Title: " + createdBook.title());
        System.out.println("- ISBN: " + createdBook.isbn());
        System.out.println("- Published Date: " + createdBook.publishedDate());
        System.out.println("- Number of Authors: " + createdBook.authors().size());
        createdBook.authors().forEach(author ->
                System.out.println("  - Author: " + author.name() + " (ID: " + author.id() + ")")
        );
    }

    @Test
    void testGetAllBooks() {
        System.out.println("\n=== Testing Get All Books ===");

        // Create test data
        Author author = new Author();
        author.setName("George Orwell");
        author.setBio("Political writer");
        author = authorRepository.save(author);

        BookRequestBody request = new BookRequestBody(
                "1984",
                "978-0451524935",
                LocalDate.of(1949, 6, 8),
                List.of(author.getId())
        );
        bookService.createBook(request);

        System.out.println("Created test book: 1984");

        // Call service
        ResponseEntity<BookResponseDto> response = bookService.getAllBooks();

        // Print results
        System.out.println("\nResponse Status: " + response.getStatusCode());
        List<BookDto> books = response.getBody().books();
        System.out.println("Total Books Found: " + books.size());

        books.forEach(book -> {
            System.out.println("\nBook Details:");
            System.out.println("- ID: " + book.id());
            System.out.println("- Title: " + book.title());
            System.out.println("- ISBN: " + book.isbn());
            System.out.println("- Published Date: " + book.publishedDate());
            System.out.println("- Number of Authors: " + book.authors().size());
            book.authors().forEach(a ->
                    System.out.println("  - Author: " + a.name())
            );
        });
    }

    @Test
    void testGetBookById() {
        System.out.println("\n=== Testing Get Book By ID ===");

        // Create a book first
        Author author = new Author();
        author.setName("F. Scott Fitzgerald");
        author.setBio("American novelist");
        author = authorRepository.save(author);

        BookRequestBody request = new BookRequestBody(
                "The Great Gatsby",
                "978-0743273565",
                LocalDate.of(1925, 4, 10),
                List.of(author.getId())
        );
        ResponseEntity<BookDto> createResponse = bookService.createBook(request);
        Long bookId = createResponse.getBody().id();

        System.out.println("Created book with ID: " + bookId);

        // Call service
        ResponseEntity<BookDto> response = bookService.getBookById(bookId);

        // Print results
        System.out.println("\nResponse Status: " + response.getStatusCode());
        BookDto book = response.getBody();
        System.out.println("Retrieved Book:");
        System.out.println("- ID: " + book.id());
        System.out.println("- Title: " + book.title());
        System.out.println("- ISBN: " + book.isbn());
        System.out.println("- Published Date: " + book.publishedDate());
        System.out.println("- Authors: " + book.authors().size());
        book.authors().forEach(a ->
                System.out.println("  - " + a.name() + " (Bio: " + a.bio() + ")")
        );
    }

    @Test
    void testUpdateBook() {
        System.out.println("\n=== Testing Update Book (PUT) ===");

        // Create original book
        Author author1 = new Author();
        author1.setName("Original Author");
        author1.setBio("Original Bio");
        author1 = authorRepository.save(author1);

        BookRequestBody createRequest = new BookRequestBody(
                "Original Title",
                "ISBN-111111",
                LocalDate.of(2020, 1, 1),
                List.of(author1.getId())
        );
        ResponseEntity<BookDto> createResponse = bookService.createBook(createRequest);
        Long bookId = createResponse.getBody().id();

        System.out.println("Created original book:");
        System.out.println("- Title: " + createResponse.getBody().title());
        System.out.println("- ISBN: " + createResponse.getBody().isbn());
        System.out.println("- Author: " + createResponse.getBody().authors().get(0).name());

        // Create new author for update
        Author author2 = new Author();
        author2.setName("Updated Author");
        author2.setBio("Updated Bio");
        author2 = authorRepository.save(author2);

        // Update request
        BookUpdateRequest updateRequest = new BookUpdateRequest(
                "Updated Title",
                "ISBN-222222",
                LocalDate.of(2024, 1, 1),
                List.of(author2.getId())
        );

        System.out.println("\nCalling updateBook with:");
        System.out.println("- New Title: " + updateRequest.title());
        System.out.println("- New ISBN: " + updateRequest.isbn());
        System.out.println("- New Author ID: " + updateRequest.authorIds());

        // Call service
        ResponseEntity<BookDto> response = bookService.updateBook(bookId, updateRequest);

        // Print results
        System.out.println("\nResponse Status: " + response.getStatusCode());
        BookDto updatedBook = response.getBody();
        System.out.println("Updated Book:");
        System.out.println("- ID: " + updatedBook.id());
        System.out.println("- Title: " + updatedBook.title());
        System.out.println("- ISBN: " + updatedBook.isbn());
        System.out.println("- Published Date: " + updatedBook.publishedDate());
        System.out.println("- Authors: " + updatedBook.authors().size());
        updatedBook.authors().forEach(a ->
                System.out.println("  - " + a.name())
        );
    }

    @Test
    void testPatchBook() {
        System.out.println("\n=== Testing Patch Book (Partial Update) ===");

        // Create original book
        Author author = new Author();
        author.setName("J.R.R. Tolkien");
        author.setBio("Lord of the Rings author");
        author = authorRepository.save(author);

        BookRequestBody createRequest = new BookRequestBody(
                "The Hobbit",
                "ISBN-333333",
                LocalDate.of(1937, 9, 21),
                List.of(author.getId())
        );
        ResponseEntity<BookDto> createResponse = bookService.createBook(createRequest);
        Long bookId = createResponse.getBody().id();

        System.out.println("Created original book:");
        System.out.println("- Title: " + createResponse.getBody().title());
        System.out.println("- ISBN: " + createResponse.getBody().isbn());

        // Patch request - only update title
        BookPatchRequest patchRequest = new BookPatchRequest(
                "The Hobbit: There and Back Again",
                null,
                null,
                null
        );

        System.out.println("\nCalling patchBook with:");
        System.out.println("- New Title: " + patchRequest.title());
        System.out.println("- ISBN: " + patchRequest.isbn() + " (null means keep original)");
        System.out.println("- Published Date: " + patchRequest.publishedDate() + " (null means keep original)");
        System.out.println("- Author IDs: " + patchRequest.authorIds() + " (null means keep original)");

        // Call service
        ResponseEntity<BookDto> response = bookService.patchBook(bookId, patchRequest);

        // Print results
        System.out.println("\nResponse Status: " + response.getStatusCode());
        BookDto patchedBook = response.getBody();
        System.out.println("Patched Book:");
        System.out.println("- ID: " + patchedBook.id());
        System.out.println("- Title: " + patchedBook.title() + " (should be updated)");
        System.out.println("- ISBN: " + patchedBook.isbn() + " (should be same as original)");
        System.out.println("- Published Date: " + patchedBook.publishedDate() + " (should be same)");
        System.out.println("- Authors count: " + patchedBook.authors().size() + " (should be same)");
        patchedBook.authors().forEach(a ->
                System.out.println("  - Author: " + a.name())
        );
    }

    @Test
    void testPatchBookRemoveAuthors() {
        System.out.println("\n=== Testing Patch Book (Remove Authors) ===");

        // Create book with authors
        Author author1 = new Author();
        author1.setName("Author 1");
        author1.setBio("Bio 1");
        author1 = authorRepository.save(author1);

        Author author2 = new Author();
        author2.setName("Author 2");
        author2.setBio("Bio 2");
        author2 = authorRepository.save(author2);

        BookRequestBody createRequest = new BookRequestBody(
                "Multi-Author Book",
                "ISBN-444444",
                LocalDate.now(),
                List.of(author1.getId(), author2.getId())
        );
        ResponseEntity<BookDto> createResponse = bookService.createBook(createRequest);
        Long bookId = createResponse.getBody().id();

        System.out.println("Created book with " + createResponse.getBody().authors().size() + " authors");

        // Patch request - empty author list
        BookPatchRequest patchRequest = new BookPatchRequest(
                null,
                null,
                null,
                List.of() // Empty list = remove all authors
        );

        System.out.println("\nCalling patchBook with empty author list (to remove all authors)");

        // Call service
        ResponseEntity<BookDto> response = bookService.patchBook(bookId, patchRequest);

        // Print results
        System.out.println("\nResponse Status: " + response.getStatusCode());
        BookDto patchedBook = response.getBody();
        System.out.println("Patched Book:");
        System.out.println("- Title: " + patchedBook.title());
        System.out.println("- Authors count: " + patchedBook.authors().size() + " (should be 0)");
    }

    @Test
    void testCreateBookWithoutAuthors() {
        System.out.println("\n=== Testing Create Book Without Authors ===");

        // Create book request without authors
        BookRequestBody request = new BookRequestBody(
                "Anonymous Book",
                "ISBN-555555",
                LocalDate.now(),
                null // No authors
        );

        System.out.println("Calling createBook without author IDs");

        // Call service
        ResponseEntity<BookDto> response = bookService.createBook(request);

        // Print results
        System.out.println("\nResponse Status: " + response.getStatusCode());
        BookDto createdBook = response.getBody();
        System.out.println("Created Book:");
        System.out.println("- Title: " + createdBook.title());
        System.out.println("- Authors count: " + createdBook.authors().size() + " (should be 0)");
    }
}