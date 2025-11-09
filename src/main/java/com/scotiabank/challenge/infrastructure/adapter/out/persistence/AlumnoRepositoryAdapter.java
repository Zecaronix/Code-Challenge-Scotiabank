package com.scotiabank.challenge.infrastructure.adapter.out.persistence;

import com.scotiabank.challenge.application.port.out.AlumnoRepositoryPort;
import com.scotiabank.challenge.domain.model.Alumno;
import lombok.RequiredArgsConstructor;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class AlumnoRepositoryAdapter implements AlumnoRepositoryPort {

  private final DatabaseClient databaseClient;

  @Override
  public Mono<Alumno> save(Alumno alumno) {
    return databaseClient.sql(
        "INSERT INTO alumno (id, nombre, apellido, estado, edad) " +
          "VALUES (:id, :nombre, :apellido, :estado, :edad)")
      .bind("id", alumno.getId())
      .bind("nombre", alumno.getNombre())
      .bind("apellido", alumno.getApellido())
      .bind("estado", alumno.getEstado())
      .bind("edad", alumno.getEdad())
      .then()
      .thenReturn(alumno);
  }

  @Override
  public Flux<Alumno> findByEstado(String estado) {
    return databaseClient.sql(
        "SELECT id, nombre, apellido, estado, edad FROM alumno WHERE estado = :estado")
      .bind("estado", estado)
      .map((row, metadata) -> new Alumno(
        row.get("id", Integer.class),
        row.get("nombre", String.class),
        row.get("apellido", String.class),
        row.get("estado", String.class),
        row.get("edad", Integer.class)
      ))
      .all();
  }

  @Override
  public Mono<Boolean> existsById(Integer id) {
    return databaseClient.sql("SELECT COUNT(*) FROM alumno WHERE id = :id")
      .bind("id", id)
      .map((row, metadata) -> row.get(0, Long.class))
      .one()
      .map(count -> count > 0);
  }

  public Mono<Void> deleteAll() {
    return databaseClient.sql("DELETE FROM alumno").then();
  }

  @Override
  public Flux<Alumno> findAll() {
    return databaseClient.sql(
        "SELECT id, nombre, apellido, estado, edad FROM alumno")
      .map((row, metadata) -> new Alumno(
        row.get("id", Integer.class),
        row.get("nombre", String.class),
        row.get("apellido", String.class),
        row.get("estado", String.class),
        row.get("edad", Integer.class)
      ))
      .all();
  }

}
