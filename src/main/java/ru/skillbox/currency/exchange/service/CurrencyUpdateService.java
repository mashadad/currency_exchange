package ru.skillbox.currency.exchange.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.skillbox.currency.exchange.client.CbrCurrencyClient;
import ru.skillbox.currency.exchange.client.xml.Valute;
import ru.skillbox.currency.exchange.entity.Currency;
import ru.skillbox.currency.exchange.repository.CurrencyRepository;

/** Synchronizes stored currencies with the Central Bank rates. */
@Slf4j
@Service
@RequiredArgsConstructor
public class CurrencyUpdateService {

  private final CbrCurrencyClient client;
  private final CurrencyRepository repository;

  /**
   * Loads current rates and saves them. A currency found by its ISO char code is updated,
   * otherwise a new one is created.
   */
  @Transactional
  public void updateCurrencies() {
    List<Currency> stored = repository.findAll();
    Map<String, Currency> byCharCode = stored.stream()
        .filter(currency -> currency.getIsoCharCode() != null)
        .collect(Collectors.toMap(Currency::getIsoCharCode, Function.identity()));
    Map<Long, Currency> legacyByNumCode = stored.stream()
        .filter(currency -> currency.getIsoCharCode() == null)
        .filter(currency -> currency.getIsoNumCode() != null)
        .collect(Collectors.toMap(Currency::getIsoNumCode, Function.identity(), (a, b) -> a));
    List<Currency> currencies = client.fetchRates().stream()
        .map(valute -> toCurrency(valute, byCharCode, legacyByNumCode))
        .toList();
    long added = currencies.stream().filter(currency -> currency.getId() == null).count();
    repository.saveAll(currencies);
    log.info("Currencies saved: {} updated, {} added", currencies.size() - added, added);
  }

  private Currency toCurrency(
      Valute valute, Map<String, Currency> byCharCode, Map<Long, Currency> legacyByNumCode) {
    Currency currency = Optional.ofNullable(byCharCode.get(valute.getCharCode()))
        .or(() -> Optional.ofNullable(legacyByNumCode.get(valute.getNumCode())))
        .orElseGet(Currency::new);
    currency.setName(valute.getName());
    currency.setNominal(valute.getNominal());
    currency.setValue(valute.getNumericValue());
    currency.setIsoNumCode(valute.getNumCode());
    currency.setIsoCharCode(valute.getCharCode());
    return currency;
  }
}