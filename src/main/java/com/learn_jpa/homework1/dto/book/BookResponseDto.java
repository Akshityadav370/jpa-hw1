package com.learn_jpa.homework1.dto.book;

import java.util.List;

public record BookResponseDto(
        List<BookDto> books
) {
}
