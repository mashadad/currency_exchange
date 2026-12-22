package ru.skillbox.currency.exchange.dto;

/**
 * Short information about a currency: its name and rate.
 *
 * @param name currency name
 * @param value exchange rate to the Russian ruble
 */
public record CurrencyShortDto(String name, Double value) {
}