package com.example.demo.service;

import com.example.demo.model.Movie;
import java.util.List;

/**
 * Interface que define los servicios de negocio para Movie
 */
public interface MovieService {

    /**
     * Obtiene todas las películas
     */
    List<Movie> getAllMovies();

    /**
     * Obtiene una película por ID
     */
    Movie getMovieById(Long id);

    /**
     * Crea una nueva película
     */
    Movie createMovie(Movie movie);

    /**
     * Actualiza una película existente
     */
    Movie updateMovie(Long id, Movie movie);

    /**
     * Elimina una película
     */
    void deleteMovie(Long id);

    /**
     * Busca películas por género
     */
    List<Movie> getMoviesByGenre(String genre);

    /**
     * Busca películas por director
     */
    List<Movie> getMoviesByDirector(String director);

    /**
     * Busca películas por año
     */
    List<Movie> getMoviesByYear(Integer year);

    /**
     * Busca películas por estado
     */
    List<Movie> getMoviesByStatus(String status);

    /**
     * Busca películas por título (búsqueda parcial)
     */
    List<Movie> searchMoviesByTitle(String title);
}