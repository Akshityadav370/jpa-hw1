package com.learn_jpa.homework1.dto.currency;

import java.util.Map;

public record CurrencyResponseDto(
        Map<String, ?> data
) {
}
