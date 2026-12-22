package ru.skillbox.currency.exchange.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Currency and its exchange rate to the Russian ruble. */
@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Currency {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequence")
  @SequenceGenerator(name = "sequence", sequenceName = "create_sequence", allocationSize = 1)
  @Column(name = "id")
  private Long id;

  @Column(name = "name")
  private String name;

  @Column(name = "nominal")
  private Long nominal;

  @Column(name = "value")
  private Double value;

  @Column(name = "iso_num_code")
  private Long isoNumCode;

  @Column(name = "iso_char_code")
  private String isoCharCode;
}