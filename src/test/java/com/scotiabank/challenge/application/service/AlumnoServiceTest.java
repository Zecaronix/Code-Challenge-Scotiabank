package com.scotiabank.challenge.application.service;

import com.scotiabank.challenge.application.port.out.AlumnoRepositoryPort;
import com.scotiabank.challenge.domain.exception.DuplicateResourceException;
import com.scotiabank.challenge.domain.model.Alumno;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Habilita Mockito para JUnit 5
class AlumnoServiceTest {

  @Mock
  private AlumnoRepositoryPort alumnoRepositoryPort; // Mock del PUERTO

  @InjectMocks
  private AlumnoService alumnoService; // La clase real que probamos

  @Test
  void grabarAlumno_DebeLanzarDuplicateResourceException_SiIdExiste() {
    // Given (Dado)
    when(alumnoRepositoryPort.existsById(1)).thenReturn(Mono.just(true));
    Alumno alumno = new Alumno(1, "Test", "User", "activo", 20);

    // When & Then (Cuando y Entonces)
    StepVerifier.create(alumnoService.grabarAlumno(alumno))
      // Verifica que se lanza la excepción correcta
      .expectError(DuplicateResourceException.class)
      .verify();

    // Verifica que el método save NUNCA fue llamado
    verify(alumnoRepositoryPort, never()).save(any(Alumno.class));
  }

  @Test
  void grabarAlumno_DebeGrabarExitosamente_SiIdNoExiste() {
    // Given
    Alumno alumno = new Alumno(2, "Nuevo", "User", "inactivo", 25);
    when(alumnoRepositoryPort.existsById(2)).thenReturn(Mono.just(false));
    when(alumnoRepositoryPort.save(alumno)).thenReturn(Mono.just(alumno));

    // When & Then
    StepVerifier.create(alumnoService.grabarAlumno(alumno))
      .expectNext(alumno) // Cambia verifyComplete() por expectNext()
      .verifyComplete();

    // Verifica que el método save SÍ fue llamado una vez
    verify(alumnoRepositoryPort, times(1)).save(alumno);
  }

}