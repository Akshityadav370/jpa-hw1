package com.learn_jpa.homework1.controller;

import com.learn_jpa.homework1.dto.currency.CurrencyResponseDto;
import com.learn_jpa.homework1.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/convertCurrency")
public class CurrencyController {

    private final CurrencyService currencyService;

    @GetMapping
    public CurrencyResponseDto converToCurrency(@RequestParam String fromCurrency, @RequestParam String toCurrency, @RequestParam Integer units) {
        System.out.println("Params"+fromCurrency);
        System.out.println("Params"+toCurrency);
        System.out.println("Params"+units);
        return currencyService.convertCurrency(fromCurrency, toCurrency, units);
    }
}
