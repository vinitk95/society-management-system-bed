package com.society.management.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.UNAUTHORIZED)
public class ValidationExpception  extends RuntimeException {
  public ValidationExpception(String message) {
    super(message);
  }

  public ValidationExpception(String message, Throwable cause) {
    super(message, cause);
  }
}
