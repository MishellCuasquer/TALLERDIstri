package com.example.demo.service;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Movie;
import com.example.demo.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación de MovieService
 * Contiene la lógica de negocio para operaciones CRUD de películas
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Movie> getAllMovies() {
        log.info("Obteniendo todas las películas");
        return movieRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Movie getMovieById(Long id) {
        log.info("Buscando película con ID: {}", id);
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Película no encontrada con ID: " + id));
    }

    @Override
    public Movie createMovie(Movie movie) {
        log.info("Creando nueva película: {}", movie.getTitle());

        // Validación adicional de negocio
        if (movie.getId() != null) {
            throw new IllegalArgumentException(
                    "Una nueva película no debe tener ID");
        }

        return movieRepository.save(movie);
    }

    @Override
    public Movie updateMovie(Long id, Movie movieDetails) {
        log.info("Actualizando película con ID: {}", id);

        Movie movie = getMovieById(id);

        // Actualizar campos
        movie.setTitle(movieDetails.getTitle());
        movie.setDirector(movieDetails.getDirector());
        movie.setGenre(movieDetails.getGenre());
        movie.setReleaseYear(movieDetails.getReleaseYear());
        movie.setRating(movieDetails.getRating());
        movie.setStatus(movieDetails.getStatus());

        return movieRepository.save(movie);
    }

    @Override
    public void deleteMovie(Long id) {
        log.info("Eliminando película con ID: {}", id);

        Movie movie = getMovieById(id);
        movieRepository.delete(movie);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Movie> getMoviesByGenre(String genre) {
        log.info("Buscando películas por género: {}", genre);
        return movieRepository.findByGenre(genre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Movie> getMoviesByDirector(String director) {
        log.info("Buscando películas por director: {}", director);
        return movieRepository.findByDirector(director);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Movie> getMoviesByYear(Integer year) {
        log.info("Buscando películas del año: {}", year);
        return movieRepository.findByReleaseYear(year);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Movie> getMoviesByStatus(String status) {
        log.info("Buscando películas con estado: {}", status);
        return movieRepository.findByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Movie> searchMoviesByTitle(String title) {
        log.info("Buscando películas que contengan: {}", title);
        return movieRepository.findByTitleContaining(title);
    }
}