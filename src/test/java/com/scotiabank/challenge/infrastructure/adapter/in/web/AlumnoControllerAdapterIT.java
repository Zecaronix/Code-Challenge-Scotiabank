package com.scotiabank.challenge.infrastructure.adapter.in.web;

import com.scotiabank.challenge.infrastructure.config.ErrorResponse;
import com.scotiabank.challenge.infrastructure.dto.AlumnoRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.test.web.reactive.server.WebTestClient;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AlumnoControllerAdapterIT {

  @Autowired
  private WebTestClient webTestClient;

  @Autowired
  private DatabaseClient databaseClient;

  @BeforeEach
  void setUp() {
    // Limpia la tabla antes de cada test
    databaseClient.sql("DELETE FROM alumno").fetch().rowsUpdated().block();
  }

  @Test
  void flujoCompleto_GrabarYObtenerAlumnos() {
    AlumnoRequest alumnoNuevo = new AlumnoRequest();
    alumnoNuevo.setId(1);
    alumnoNuevo.setNombre("Carlos");
    alumnoNuevo.setApellido("Soto");
    alumnoNuevo.setEstado("activo");
    alumnoNuevo.setEdad(30);

    webTestClient.post().uri("/alumnos")
      .contentType(MediaType.APPLICATION_JSON)
      .bodyValue(alumnoNuevo)
      .exchange()
      .expectStatus().isCreated();

    webTestClient.post().uri("/alumnos")
      .contentType(MediaType.APPLICATION_JSON)
      .bodyValue(alumnoNuevo)
      .exchange()
      .expectStatus().isBadRequest()
      .expectBody(ErrorResponse.class)
      .value(error -> {
        assertThat(error.getStatus()).isEqualTo(400);
        assertThat(error.getMessage()).contains("ya existe");
      });

    AlumnoRequest alumnoInactivo = new AlumnoRequest();
    alumnoInactivo.setId(2);
    alumnoInactivo.setNombre("Ana");
    alumnoInactivo.setApellido("Gomez");
    alumnoInactivo.setEstado("inactivo");
    alumnoInactivo.setEdad(28);

    webTestClient.post().uri("/alumnos")
      .contentType(MediaType.APPLICATION_JSON)
      .bodyValue(alumnoInactivo)
      .exchange()
      .expectStatus().isCreated();

    webTestClient.get().uri("/alumnos/activos")
      .exchange()
      .expectStatus().isOk()
      .expectBody()
      .jsonPath("$").isArray()
      .jsonPath("$.length()").isEqualTo(1)
      .jsonPath("$[0].nombre").isEqualTo("Carlos");
  }

  @Test
  void grabarAlumno_DebeFallarPorValidacion() {
    AlumnoRequest alumnoInvalido = new AlumnoRequest();
    alumnoInvalido.setId(3);
    alumnoInvalido.setNombre("");
    alumnoInvalido.setApellido("Paz");
    alumnoInvalido.setEstado("OTRO");
    alumnoInvalido.setEdad(0);

    webTestClient.post().uri("/alumnos")
      .contentType(MediaType.APPLICATION_JSON)
      .bodyValue(alumnoInvalido)
      .exchange()
      .expectStatus().isBadRequest()
      .expectBody(ErrorResponse.class)
      .value(error -> {
        assertThat(error.getMessage()).containsAnyOf(
          "nombre", "estado", "edad"
        );
      });
  }
}