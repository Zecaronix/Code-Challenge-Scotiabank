package com.scotiabank.challenge.infrastructure.adapter.out.persistence;

import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface SpringDataR2dbcAlumnoRepository extends R2dbcRepository<AlumnoEntity, Integer> {
  Flux<AlumnoEntity> findByEstado(String estado);
}