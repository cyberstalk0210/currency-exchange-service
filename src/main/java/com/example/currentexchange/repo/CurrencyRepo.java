package com.example.currentexchange.repo;

import com.example.currentexchange.model.Currency;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyRepo extends JpaRepository<Currency, Long> {
    List<Currency> findByNameContainingIgnoreCase(String name);
    List<Currency> findByCode(String code);
    List<Currency> findByDate(LocalDate date);
    Optional<Currency> findByCodeAndDate(String code, LocalDate date);
}
