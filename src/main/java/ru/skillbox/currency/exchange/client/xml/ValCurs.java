package ru.skillbox.currency.exchange.client.xml;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.Setter;

/** Root element of the Central Bank daily rates XML. */
@Getter
@Setter
@XmlRootElement(name = "ValCurs")
@XmlAccessorType(XmlAccessType.FIELD)
public class ValCurs {

  @XmlAttribute(name = "Date")
  private String date;

  @XmlElement(name = "Valute")
  private List<Valute> valutes = new ArrayList<>();
}