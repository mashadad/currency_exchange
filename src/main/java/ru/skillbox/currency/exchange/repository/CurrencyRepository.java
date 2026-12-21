package ru.skillbox.currency.exchange.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.skillbox.currency.exchange.entity.Currency;

/** Data access for currencies. */
public interface CurrencyRepository extends JpaRepository<Currency, Long> {

  Currency findByIsoNumCode(Long isoNumCode);
}