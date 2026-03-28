package org.universidad.exception;

/**
 * Excepción personalizada para errores de validación en la aplicación.
 */
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
