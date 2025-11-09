package com.scotiabank.challenge.application.port.in;

import com.scotiabank.challenge.domain.model.Alumno;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AlumnoUseCase {
  Mono<Alumno> grabarAlumno(Alumno alumno);  // Cambiar a Mono<Alumno>
  Flux<Alumno> obtenerAlumnosActivos();
  Flux<Alumno> obtenerAlumnosInactivos();
  Flux<Alumno> obtenerTodosLosAlumnos();
}
