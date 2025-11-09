package com.scotiabank.challenge.infrastructure.dto;

import com.scotiabank.challenge.domain.model.Alumno;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AlumnoRequest {

  @NotNull(message = "El ID es obligatorio")
  @Positive(message = "El ID debe ser un número positivo")
  private Integer id;

  @NotBlank(message = "El nombre es obligatorio")
  @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
  private String nombre;

  @NotBlank(message = "El apellido es obligatorio")
  @Size(min = 2, max = 100, message = "El apellido debe tener entre 2 y 100 caracteres")
  private String apellido;

  @NotBlank(message = "El estado es obligatorio")
  @Pattern(regexp = "^(activo|inactivo)$", message = "El estado debe ser 'activo' o 'inactivo'")
  private String estado;

  @NotNull(message = "La edad es obligatoria")
  @Min(value = 18, message = "La edad debe ser mayor o igual a 18")
  @Max(value = 100, message = "La edad debe ser menor o igual a 100")
  private Integer edad;

  public Alumno toDomainModel() {
    return new Alumno(this.id, this.nombre, this.apellido, this.estado, this.edad);
  }
}