package com.example.currentexchange.controller;

import com.example.currentexchange.dto.CurrencyDto;
import com.example.currentexchange.model.Currency;
import com.example.currentexchange.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/currencies")
public class CurrencyController {

    private final CurrencyService currencyService;

    @GetMapping
    public List<Currency> getAll(@RequestParam(required = false) String name,
                                 @RequestParam(required = false) String code,
                                 @RequestParam(required = false) LocalDate date) {
        return currencyService.getAll(name, code, date);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Currency create(@RequestBody CurrencyDto currency) {
        return currencyService.save(currency);
    }
}
