package ru.skillbox.currency.exchange.config;

import java.time.Duration;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.client.RestTemplate;

/** Application beans and scheduling support. */
@Configuration
@EnableScheduling
public class AppConfig {

  private static final Duration CONNECT_TIMEOUT = Duration.ofSeconds(10);
  private static final Duration READ_TIMEOUT = Duration.ofSeconds(30);

  /** Creates the HTTP client used to download currency rates. */
  @Bean
  public RestTemplate restTemplate(RestTemplateBuilder builder) {
    return builder
        .setConnectTimeout(CONNECT_TIMEOUT)
        .setReadTimeout(READ_TIMEOUT)
        .defaultHeader(HttpHeaders.USER_AGENT, "Mozilla/5.0")
        .build();
  }
}