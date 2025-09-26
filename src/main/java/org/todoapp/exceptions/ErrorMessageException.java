package org.todoapp.exceptions;

public class ErrorMessageException extends RuntimeException {
  public ErrorMessageException(String message) {
    super(message);
  }
}
