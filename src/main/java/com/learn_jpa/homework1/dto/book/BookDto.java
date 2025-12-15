package com.learn_jpa.homework1.dto.book;

import java.time.LocalDate;
import java.util.List;

public record BookDto(
        Long id,
        String title,
        String isbn,
        LocalDate publishedDate,
        List<AuthorsOfBookDto> authors
) {
}
