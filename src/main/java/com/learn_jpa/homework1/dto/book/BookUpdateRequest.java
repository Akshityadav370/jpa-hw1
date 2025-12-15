package com.learn_jpa.homework1.dto.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

public record BookUpdateRequest(
        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "ISBN is required")
        String isbn,

        @NotNull(message = "Published date is required")
        LocalDate publishedDate,

        List<Long> authorIds
) {}
