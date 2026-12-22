package ru.skillbox.currency.exchange.client.xml;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import lombok.Getter;
import lombok.Setter;

/** Single currency from the Central Bank daily rates XML. */
@Getter
@Setter
@XmlAccessorType(XmlAccessType.FIELD)
public class Valute {

  @XmlElement(name = "NumCode")
  private Long numCode;

  @XmlElement(name = "CharCode")
  private String charCode;

  @XmlElement(name = "Nominal")
  private Long nominal;

  @XmlElement(name = "Name")
  private String name;

  @XmlElement(name = "Value")
  private String value;

  /** Returns the rate as a number; the XML uses a comma as the decimal separator. */
  public Double getNumericValue() {
    return Double.valueOf(value.replace(',', '.'));
  }
}