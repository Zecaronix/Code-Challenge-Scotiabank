package com.scotiabank.challenge.application.service;

import com.scotiabank.challenge.application.port.in.AlumnoUseCase;
import com.scotiabank.challenge.application.port.out.AlumnoRepositoryPort;
import com.scotiabank.challenge.domain.exception.DuplicateResourceException;
import com.scotiabank.challenge.domain.model.Alumno;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AlumnoService implements AlumnoUseCase {

  private final AlumnoRepositoryPort alumnoRepositoryPort;

  @Override
  public Mono<Alumno> grabarAlumno(Alumno alumno) {
    return alumnoRepositoryPort.existsById(alumno.getId())
      .flatMap(existe -> {
        if (existe) {
          return Mono.error(new DuplicateResourceException("El alumno con id " + alumno.getId() + " ya existe."));
        }
        return alumnoRepositoryPort.save(alumno);
      });
  }

  @Override
  public Flux<Alumno> obtenerAlumnosActivos() {
    return alumnoRepositoryPort.findByEstado("activo");
  }

  @Override
  public Flux<Alumno> obtenerAlumnosInactivos() {
    return alumnoRepositoryPort.findByEstado("inactivo");
  }

  @Override
  public Flux<Alumno> obtenerTodosLosAlumnos() {
    return alumnoRepositoryPort.findAll();
  }
}
