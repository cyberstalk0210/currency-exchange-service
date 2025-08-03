package com.example.currentexchange.mapper;

import com.example.currentexchange.dto.CurrencyDto;
import com.example.currentexchange.model.Currency;
import org.mapstruct.Mapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface CurrencyMapper {
    default Currency toEntity(CurrencyDto dto) {
        return Currency.builder()
                .currencyId(dto.getId())
                .code(dto.getCode())
                .name(dto.getCcy())
                .rate(new BigDecimal(dto.getRate()))
                .date(LocalDate.parse(dto.getDate(), DateTimeFormatter.ofPattern("dd.MM.yyyy")))
                .build();
    }
}

