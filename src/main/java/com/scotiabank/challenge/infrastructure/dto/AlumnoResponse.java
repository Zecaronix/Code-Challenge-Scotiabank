package com.scotiabank.challenge.infrastructure.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AlumnoResponse {
  private String mensaje;
  private Integer id;
}
