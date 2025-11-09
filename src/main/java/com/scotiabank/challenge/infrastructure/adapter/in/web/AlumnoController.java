package com.scotiabank.challenge.infrastructure.adapter.in.web;

import com.scotiabank.challenge.application.port.in.AlumnoUseCase;
import com.scotiabank.challenge.domain.model.Alumno;
import com.scotiabank.challenge.infrastructure.dto.AlumnoRequest;
import com.scotiabank.challenge.infrastructure.dto.AlumnoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/alumnos")
@RequiredArgsConstructor
public class AlumnoController {

  private final AlumnoUseCase alumnoUseCase;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Mono<AlumnoResponse> grabarAlumno(@Valid @RequestBody AlumnoRequest alumnoRequest) {
    return alumnoUseCase.grabarAlumno(alumnoRequest.toDomainModel())
      .map(alumno -> new AlumnoResponse("Alumno grabado exitosamente", alumno.getId()));
  }

  @GetMapping
  public Flux<Alumno> obtenerTodosLosAlumnos() {
    return alumnoUseCase.obtenerTodosLosAlumnos();
  }

  @GetMapping("/activos")
  public Flux<Alumno> obtenerAlumnosActivos() {
    return alumnoUseCase.obtenerAlumnosActivos();
  }

  @GetMapping("/inactivos")
  public Flux<Alumno> obtenerAlumnosInactivos() {
    return alumnoUseCase.obtenerAlumnosInactivos();
  }
}
