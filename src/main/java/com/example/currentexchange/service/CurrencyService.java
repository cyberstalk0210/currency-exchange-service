package com.example.currentexchange.service;

import com.example.currentexchange.dto.CurrencyDto;
import com.example.currentexchange.mapper.CurrencyMapper;
import com.example.currentexchange.model.Currency;
import com.example.currentexchange.repo.CurrencyRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CurrencyService {

    private final CurrencyRepo  currencyRepo;

    private final RestTemplate restTemplate ;
    private final CurrencyMapper currencyMapper;
    String url = "https://cbu.uz/en/arkhiv-kursov-valyut/json/";

    @Transactional
    public void fetchExchangeRates() {
        ResponseEntity<CurrencyDto[]> response = restTemplate.getForEntity(url, CurrencyDto[].class);
        System.out.println("Currencies response: " + Arrays.toString(response.getBody()));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        for (CurrencyDto currencyDto : response.getBody()) {
            LocalDate date = LocalDate.parse(currencyDto.getDate(), formatter);

            Currency currency = currencyRepo.findByCodeAndDate(currencyDto.getCode(), date).orElse(
                    Currency.builder()
                            .code(currencyDto.getCode())
                            .date(date)
                            .currencyId(currencyDto.getId())
                            .name(currencyDto.getCcy())
                            .rate(new BigDecimal(currencyDto.getRate()))
                            .build()
            );

            currency.setDate(currency.getDate());
            currency.setRate(currency.getRate());
            currencyRepo.save(currency);
        }
    }

        public List<Currency> getAll(String name, String code, LocalDate date) {
            if (name != null) return currencyRepo.findByNameContainingIgnoreCase(name);
            if (code != null) return currencyRepo.findByCode(code);
            if (date != null) return currencyRepo.findByDate(date);
            return currencyRepo.findAll();
        }

        public Currency getById(Long id) {
            return currencyRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Currency not found"));
        }

        public Currency save(CurrencyDto currency) {
            Currency entity = currencyMapper.toEntity(currency);
            System.out.println("Saqlanayotgan entity: " + entity);
            return currencyRepo.save(entity);
        }

        public Currency update(Long id, Currency updated) {
            Currency existing = getById(id);
            existing.setName(updated.getName());
            existing.setCode(updated.getCode());
            existing.setRate(updated.getRate());
            existing.setDate(updated.getDate());
            return currencyRepo.save(existing);
        }

        public void delete(Long id) {
            currencyRepo.deleteById(id);
        }
}
