package org.todoapp.exceptions;

public class InvalidSignUpException extends RuntimeException {
  public InvalidSignUpException(String message) {
    super(message);
  }
}
