package ru.skillbox.currency.exchange.exception;

/** Thrown when currency rates cannot be loaded from the Central Bank. */
public class CbrClientException extends RuntimeException {

  /** Creates an exception with a message and the original cause. */
  public CbrClientException(String message, Throwable cause) {
    super(message, cause);
  }
}