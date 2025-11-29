package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

/**
 * Clase principal de la aplicación Movie API
 * Punto de entrada de Spring Boot
 */
@SpringBootApplication
@Slf4j
public class CuasquerMovieApiApplication {

    public static void main(String[] args) {
        log.info("========================================");
        log.info("Iniciando Movie API Application");
        log.info("========================================");

        SpringApplication.run(CuasquerMovieApiApplication.class, args);

        log.info("========================================");
        log.info("Movie API iniciada correctamente");
        log.info("Documentación disponible en: http://localhost:3001/api/movies");
        log.info("========================================");
    }
}