package com.scotiabank.challenge.infrastructure.adapter.out.persistence;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("alumno")
public class AlumnoEntity {

  @Id
  private Integer id;  // Debe ser null para INSERT
  private String nombre;
  private String apellido;
  private String estado;
  private Integer edad;
}
