package com.learn_jpa.homework1.service;

import com.learn_jpa.homework1.dto.currency.CurrencyResponseDto;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CurrencyService {
    private final RestClient restClient;

    Logger log = LoggerFactory.getLogger(CurrencyService.class);

    public CurrencyResponseDto convertCurrency(String base, String toConvert, Integer units) {
        log.trace("Getting the converted currency");

        try {
            log.info("Attempting the rest client call");
            CurrencyResponseDto result = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .queryParam("base_currency", base)
                            .queryParam("currencies", toConvert)
                            .build()
                    )
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        throw new RuntimeException("could not fetch");
                    })
                    .body(CurrencyResponseDto.class);
            Double rate = (Double) result.data().get("INR");
            Double converted = rate * units;
            CurrencyResponseDto newRes =
                    new CurrencyResponseDto(Map.of("INR", converted));
            System.out.println("Currency response:"+ result);
            log.debug("Successfully retrieved data");
            log.trace("Information from the api:{}", result.data());
            return newRes;
        } catch (Exception e) {
            log.error("Exception in convertCurrency", e);
            throw new RuntimeException(e);
        }
    }
}
// https://api.freecurrencyapi.com/v1/latest?apikey=fca_live_O2XcqDbqWWKm2q19A3kJQ7a4wH6k22mgSnrI7xge&currencies=USD&base_currency=INR
