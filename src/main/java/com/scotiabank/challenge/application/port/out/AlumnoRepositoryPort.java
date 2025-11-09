package com.scotiabank.challenge.application.port.out;

import com.scotiabank.challenge.domain.model.Alumno;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AlumnoRepositoryPort {
  Mono<Alumno> save(Alumno alumno);
  Flux<Alumno> findByEstado(String estado);
  Mono<Boolean> existsById(Integer id);
  Flux<Alumno> findAll();
}
