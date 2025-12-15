package com.learn_jpa.homework1.dto.author;

public record BooksOfAuthorDto(
        Long id,
        String title,
        String publishedDate,
        String isbn
) {
}
