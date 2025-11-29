package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Entidad Movie que representa una película en el sistema
 * Mapea la tabla 'movies' en la base de datos
 */
@Entity
@Table(name = "movies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título no puede exceder 200 caracteres")
    @Column(nullable = false, length = 200)
    private String title;

    @NotBlank(message = "El director es obligatorio")
    @Size(max = 150, message = "El nombre del director no puede exceder 150 caracteres")
    @Column(nullable = false, length = 150)
    private String director;

    @NotBlank(message = "El género es obligatorio")
    @Size(max = 50, message = "El género no puede exceder 50 caracteres")
    @Column(nullable = false, length = 50)
    private String genre;

    @NotNull(message = "El año de lanzamiento es obligatorio")
    @Min(value = 1888, message = "El año debe ser mayor o igual a 1888")
    @Max(value = 2100, message = "El año debe ser menor o igual a 2100")
    @Column(name = "release_year", nullable = false)
    private Integer releaseYear;

    @NotNull(message = "La calificación es obligatoria")
    @DecimalMin(value = "0.0", message = "La calificación debe ser mayor o igual a 0")
    @DecimalMax(value = "10.0", message = "La calificación debe ser menor o igual a 10")
    @Column(nullable = false, precision = 3, scale = 1)
    private BigDecimal rating;

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "ACTIVE|INACTIVE|ARCHIVED", message = "El estado debe ser ACTIVE, INACTIVE o ARCHIVED")
    @Column(nullable = false, length = 20)
    private String status;
}