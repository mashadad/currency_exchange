package ru.skillbox.currency.exchange.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import ru.skillbox.currency.exchange.exception.CbrClientException;
import ru.skillbox.currency.exchange.service.CurrencyUpdateService;

/** Starts the currency update on a schedule. */
@Slf4j
@Component
@RequiredArgsConstructor
public class CurrencyUpdateScheduler {

  private final CurrencyUpdateService updateService;

  /** Updates currencies every hour; a failed run is logged and retried on the next one. */
  @Scheduled(
      fixedRateString = "${currency.cbr.update-rate-ms}",
      initialDelayString = "${currency.cbr.initial-delay-ms}")
  public void updateCurrencies() {
    log.info("Scheduled currency update started");
    try {
      updateService.updateCurrencies();
    } catch (CbrClientException | RestClientException | DataAccessException e) {
      log.error("Currency update failed: {}", e.getMessage(), e);
    }
  }
}