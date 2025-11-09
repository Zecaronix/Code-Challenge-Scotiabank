package com.scotiabank.challenge.infrastructure.config;

import com.scotiabank.challenge.domain.exception.DuplicateResourceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import reactor.core.publisher.Mono;
import java.util.stream.Collectors;

@RestControllerAdvice // Marca esta clase como el manejador global
public class GlobalExceptionHandler {

  /**
   * Captura el error de ID duplicado (400 Bad Request).
   * Usa la excepción personalizada 'DuplicateResourceException'.
   */
  @ExceptionHandler(DuplicateResourceException.class)
  public Mono<ResponseEntity<ErrorResponse>> handleDuplicateResource(DuplicateResourceException ex) {
    ErrorResponse error = new ErrorResponse(
      HttpStatus.BAD_REQUEST.value(),
      "Bad Request",
      ex.getMessage());
    return Mono.just(ResponseEntity.badRequest().body(error));
  }

  /**
   * Captura errores de validación de @Valid (400 Bad Request).
   */
  @ExceptionHandler(WebExchangeBindException.class)
  public Mono<ResponseEntity<ErrorResponse>> handleValidationErrors(WebExchangeBindException ex) {
    String message = ex.getBindingResult()
      .getFieldErrors()
      .stream()
      .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
      .collect(Collectors.joining("; ")); // Une todos los errores

    ErrorResponse error = new ErrorResponse(
      HttpStatus.BAD_REQUEST.value(),
      "Validation Error",
      message);
    return Mono.just(ResponseEntity.badRequest().body(error));
  }

  /**
   * Captura genérica para cualquier error no controlado (500 Internal Server Error).
   * Esto evita que el stack trace llegue al cliente.
   */
  @ExceptionHandler(Exception.class)
  public Mono<ResponseEntity<ErrorResponse>> handleGenericException(Exception ex) {
    // Loggear el error completo para el desarrollador
    System.err.println("Error no controlado: " + ex.getMessage());
    ex.printStackTrace();

    // Enviar un mensaje limpio al usuario
    ErrorResponse error = new ErrorResponse(
      HttpStatus.INTERNAL_SERVER_ERROR.value(),
      "Internal Server Error",
      "Ocurrió un error inesperado en el servidor.");

    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error));
  }
}