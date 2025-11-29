package com.example.demo.controller;

import com.example.demo.model.Movie;
import com.example.demo.service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para operaciones CRUD de Movie
 * Implementa arquitectura RESTful con los verbos HTTP apropiados
 */
@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class MovieController {

    private final MovieService movieService;

    /**
     * GET /api/movies
     * Obtiene todas las películas
     */
    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies() {
        log.info("GET /api/movies - Obteniendo todas las películas");
        List<Movie> movies = movieService.getAllMovies();
        return ResponseEntity.ok(movies);
    }

    /**
     * GET /api/movies/{id}
     * Obtiene una película específica por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        log.info("GET /api/movies/{} - Obteniendo película", id);
        Movie movie = movieService.getMovieById(id);
        return ResponseEntity.ok(movie);
    }

    /**
     * POST /api/movies
     * Crea una nueva película
     */
    @PostMapping
    public ResponseEntity<Movie> createMovie(@Valid @RequestBody Movie movie) {
        log.info("POST /api/movies - Creando nueva película");
        Movie createdMovie = movieService.createMovie(movie);
        return new ResponseEntity<>(createdMovie, HttpStatus.CREATED);
    }

    /**
     * PUT /api/movies/{id}
     * Actualiza una película existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody Movie movie) {
        log.info("PUT /api/movies/{} - Actualizando película", id);
        Movie updatedMovie = movieService.updateMovie(id, movie);
        return ResponseEntity.ok(updatedMovie);
    }

    /**
     * DELETE /api/movies/{id}
     * Elimina una película
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteMovie(@PathVariable Long id) {
        log.info("DELETE /api/movies/{} - Eliminando película", id);
        movieService.deleteMovie(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Película eliminada exitosamente");
        response.put("id", id.toString());

        return ResponseEntity.ok(response);
    }

    // ========== ENDPOINTS DE BÚSQUEDA ==========

    /**
     * GET /api/movies/search/genre/{genre}
     * Busca películas por género
     */
    @GetMapping("/search/genre/{genre}")
    public ResponseEntity<List<Movie>> getMoviesByGenre(@PathVariable String genre) {
        log.info("GET /api/movies/search/genre/{}", genre);
        List<Movie> movies = movieService.getMoviesByGenre(genre);
        return ResponseEntity.ok(movies);
    }

    /**
     * GET /api/movies/search/director/{director}
     * Busca películas por director
     */
    @GetMapping("/search/director/{director}")
    public ResponseEntity<List<Movie>> getMoviesByDirector(@PathVariable String director) {
        log.info("GET /api/movies/search/director/{}", director);
        List<Movie> movies = movieService.getMoviesByDirector(director);
        return ResponseEntity.ok(movies);
    }

    /**
     * GET /api/movies/search/year/{year}
     * Busca películas por año
     */
    @GetMapping("/search/year/{year}")
    public ResponseEntity<List<Movie>> getMoviesByYear(@PathVariable Integer year) {
        log.info("GET /api/movies/search/year/{}", year);
        List<Movie> movies = movieService.getMoviesByYear(year);
        return ResponseEntity.ok(movies);
    }

    /**
     * GET /api/movies/search/status/{status}
     * Busca películas por estado
     */
    @GetMapping("/search/status/{status}")
    public ResponseEntity<List<Movie>> getMoviesByStatus(@PathVariable String status) {
        log.info("GET /api/movies/search/status/{}", status);
        List<Movie> movies = movieService.getMoviesByStatus(status);
        return ResponseEntity.ok(movies);
    }

    /**
     * GET /api/movies/search/title?q={query}
     * Busca películas por título (búsqueda parcial)
     */
    @GetMapping("/search/title")
    public ResponseEntity<List<Movie>> searchMoviesByTitle(
            @RequestParam(name = "q") String query) {
        log.info("GET /api/movies/search/title?q={}", query);
        List<Movie> movies = movieService.searchMoviesByTitle(query);
        return ResponseEntity.ok(movies);
    }

    /**
     * GET /api/movies/health
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Movie API");
        return ResponseEntity.ok(response);
    }
}