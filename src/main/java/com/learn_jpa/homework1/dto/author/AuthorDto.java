package com.learn_jpa.homework1.dto.author;

import java.util.List;

public record AuthorDto(
    Long id,
    String name,
    String bio,
    List<BooksOfAuthorDto> books
) {
}
