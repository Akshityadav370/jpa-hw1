package com.learn_jpa.homework1.dto.book;

import java.time.LocalDate;
import java.util.List;

public record BookRequestBody(
        String title,
        String isbn,
        LocalDate publishedDate,
        List<Long> authorIds
) {
}
