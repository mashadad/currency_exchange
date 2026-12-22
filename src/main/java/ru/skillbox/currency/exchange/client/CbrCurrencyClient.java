package ru.skillbox.currency.exchange.client;

import java.io.ByteArrayInputStream;
import java.util.List;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import ru.skillbox.currency.exchange.client.xml.ValCurs;
import ru.skillbox.currency.exchange.client.xml.Valute;
import ru.skillbox.currency.exchange.exception.CbrClientException;

/** Downloads daily currency rates from the Central Bank of Russia. */
@Slf4j
@Component
@RequiredArgsConstructor
public class CbrCurrencyClient {

  private final RestTemplate restTemplate;

  @Value("${currency.cbr.url}")
  private String url;

  /** Loads the current rates of all currencies published by the Central Bank. */
  public List<Valute> fetchRates() {
    log.info("Loading currency rates from {}", url);
    byte[] body = restTemplate.getForObject(url, byte[].class);
    if (body == null || body.length == 0) {
      throw new CbrClientException("Empty response from " + url, null);
    }
    ValCurs valCurs = parse(body);
    log.info("Loaded {} currencies, rates date {}",
        valCurs.getValutes().size(), valCurs.getDate());
    return valCurs.getValutes();
  }

  private ValCurs parse(byte[] body) {
    try {
      XMLInputFactory factory = XMLInputFactory.newFactory();
      factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
      factory.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
      XMLStreamReader reader = factory.createXMLStreamReader(new ByteArrayInputStream(body));
      return (ValCurs) JAXBContext.newInstance(ValCurs.class)
          .createUnmarshaller()
          .unmarshal(reader);
    } catch (JAXBException | XMLStreamException e) {
      throw new CbrClientException("Failed to parse currency rates XML", e);
    }
  }
}