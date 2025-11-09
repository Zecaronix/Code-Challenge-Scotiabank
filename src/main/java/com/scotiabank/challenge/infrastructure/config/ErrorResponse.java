package com.scotiabank.challenge.infrastructure.config;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ErrorResponse {
  // Genera el timestamp automáticamente
  private final LocalDateTime timestamp = LocalDateTime.now();
  private final int status;
  private final String error;
  private final String message;

  public ErrorResponse(int status, String error, String message) {
    this.status = status;
    this.error = error;
    this.message = message;
  }
}