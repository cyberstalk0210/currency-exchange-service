package com.example.currentexchange;

import com.example.currentexchange.dto.CurrencyDto;
import com.example.currentexchange.mapper.CurrencyMapper;
import com.example.currentexchange.model.Currency;
import com.example.currentexchange.repo.CurrencyRepo;
import com.example.currentexchange.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.List;

@SpringBootApplication
@EnableScheduling
@RequiredArgsConstructor
public class CurrentExchangeApplication {

    private final CurrencyMapper currencyMapper;
    private final CurrencyRepo  currencyRepo;
    private final CurrencyService  currencyService;


    public static void main(String[] args) {
        SpringApplication.run(CurrentExchangeApplication.class, args);
//        fetchAndSaveExchangeRates();
    }
}
