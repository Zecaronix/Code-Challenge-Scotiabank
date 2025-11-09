package com.scotiabank.challenge.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alumno {
  private Integer id;
  private String nombre;
  private String apellido;
  private String estado;
  private int edad;
}