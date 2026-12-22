package ru.skillbox.currency.exchange.mapper;

import org.mapstruct.Mapper;
import ru.skillbox.currency.exchange.dto.CurrencyDto;
import ru.skillbox.currency.exchange.dto.CurrencyShortDto;
import ru.skillbox.currency.exchange.entity.Currency;

/** Converts currency entities to DTOs and back. */
@Mapper(componentModel = "spring")
public interface CurrencyMapper {

  CurrencyDto convertToDto(Currency currency);

  Currency convertToEntity(CurrencyDto currencyDto);

  CurrencyShortDto convertToShortDto(Currency currency);
}