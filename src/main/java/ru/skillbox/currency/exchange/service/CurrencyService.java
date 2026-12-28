package ru.skillbox.currency.exchange.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ru.skillbox.currency.exchange.dto.CurrencyDto;
import ru.skillbox.currency.exchange.dto.CurrencyListDto;
import ru.skillbox.currency.exchange.dto.CurrencyShortDto;
import ru.skillbox.currency.exchange.entity.Currency;
import ru.skillbox.currency.exchange.mapper.CurrencyMapper;
import ru.skillbox.currency.exchange.repository.CurrencyRepository;

/** Currency operations: lookup, conversion and creation. */
@Slf4j
@Service
@RequiredArgsConstructor
public class CurrencyService {
  private final CurrencyMapper mapper;
  private final CurrencyRepository repository;

  /** Returns the currency with the given id. */
  public CurrencyDto getById(Long id) {
    log.info("CurrencyService method getById executed");
    Currency currency = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Currency not found with id: " + id));
    return mapper.convertToDto(currency);
  }

  /** Returns all currencies sorted by name with their current rates. */
  public CurrencyListDto getAll() {
    log.info("CurrencyService method getAll executed");
    List<CurrencyShortDto> currencies = repository.findAll(Sort.by("name")).stream()
        .map(mapper::convertToShortDto)
        .toList();
    return new CurrencyListDto(currencies);
  }

  /** Converts the amount to rubles using the rate of the currency with the given numeric code. */
  public Double convertValue(Long value, Long numCode) {
    log.info("CurrencyService method convertValue executed");
    Currency currency = repository.findByIsoNumCode(numCode);
    return value * currency.getValue() / currency.getNominal();
  }

  /** Creates a new currency. */
  public CurrencyDto create(CurrencyDto dto) {
    log.info("CurrencyService method create executed");
    return mapper.convertToDto(repository.save(mapper.convertToEntity(dto)));
  }
}