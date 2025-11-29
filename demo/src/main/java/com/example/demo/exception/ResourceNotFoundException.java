// ResourceNotFoundException.java
package com.example.demo.exception;
import lombok.extern.slf4j.Slf4j;

@Slf4j

/**
 * Excepción lanzada cuando no se encuentra un recurso solicitado.
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * Crea una nueva instancia con un mensaje de error.
     *
     * @param message el mensaje de error
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    /**
     * Crea una nueva instancia con un mensaje de error formateado.
     *
     * @param resourceName el nombre del recurso que no se encontró (ej. "Pelicula", "Usuario")
     * @param fieldName el nombre del campo por el que se buscó (ej. "id", "email")
     * @param fieldValue el valor del campo que no se encontró
     */
    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s no encontrad%s con %s: '%s'", 
            resourceName, 
            resourceName.endsWith("a") ? "a" : "o", // Para concordancia de género en español
            fieldName, 
            fieldValue));
    }
}

// ================================================


// ================================================

