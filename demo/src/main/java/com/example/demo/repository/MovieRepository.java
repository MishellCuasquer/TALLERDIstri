package com.example.demo.repository;

import com.example.demo.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para operaciones de base de datos de Movie
 * Extiende JpaRepository para obtener métodos CRUD básicos
 */
@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    /**
     * Busca películas por género
     */
    List<Movie> findByGenre(String genre);

    /**
     * Busca películas por director
     */
    List<Movie> findByDirector(String director);

    /**
     * Busca películas por año de lanzamiento
     */
    List<Movie> findByReleaseYear(Integer releaseYear);

    /**
     * Busca películas por estado
     */
    List<Movie> findByStatus(String status);

    /**
     * Busca películas cuyo título contenga el texto proporcionado
     */
    @Query("SELECT m FROM Movie m WHERE LOWER(m.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Movie> findByTitleContaining(@Param("title") String title);

    /**
     * Busca película por título exacto
     */
    Optional<Movie> findByTitle(String title);

    /**
     * Cuenta películas por género
     */
    Long countByGenre(String genre);
}