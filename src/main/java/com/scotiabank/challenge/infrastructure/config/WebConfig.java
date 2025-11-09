package com.scotiabank.challenge.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.CorsRegistry;
import org.springframework.web.reactive.config.WebFluxConfigurer;

@Configuration
public class WebConfig implements WebFluxConfigurer {

  @Override
  public void addCorsMappings(CorsRegistry registry) {
    registry.addMapping("/**") // Aplica a todos los endpoints
      .allowedOrigins("http://localhost:3000") // Permite tu frontend (ej. React/Angular)
      .allowedMethods("GET", "POST", "PUT", "DELETE") // Métodos permitidos
      .allowedHeaders("*"); // Permite todos los headers
  }
}