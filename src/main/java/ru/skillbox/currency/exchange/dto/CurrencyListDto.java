package ru.skillbox.currency.exchange.dto;

import java.util.List;

/**
 * List of currencies returned by the API.
 *
 * @param currencies currencies with their rates
 */
public record CurrencyListDto(List<CurrencyShortDto> currencies) {
}