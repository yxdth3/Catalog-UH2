package com.events.catalog.infraestructure.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * GlobalExceptionHandler: Manejo centralizado de excepciones
 *
 * @RestControllerAdvice: Captura excepciones de TODOS los controladores
 *
 * VENTAJAS:
 * - Respuestas de error consistentes en toda la API
 * - Códigos HTTP apropiados (400, 404, 409, 500)
 * - Mensajes de error claros y descriptivos
 * - No repetir try-catch en cada controlador
 *
 * EXCEPCIONES MANEJADAS:
 * - NotFoundException → 404 Not Found
 * - DuplicateException → 409 Conflict
 * - MethodArgumentNotValidException → 400 Bad Request (validaciones)
 * - Exception → 500 Internal Server Error (errores inesperados)
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja: Recurso no encontrado
     * Retorna: 404 Not Found
     *
     * Ejemplo: GET /api/events/999 donde el ID 999 no existe
     */
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(
            NotFoundException ex,
            HttpServletRequest request
    ) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error("Not Found")
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    /**
     * Maneja: Recurso duplicado
     * Retorna: 409 Conflict
     *
     * Ejemplo: Intentar crear dos eventos con el mismo nombre
     */
    @ExceptionHandler(DuplicateException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateException(
            DuplicateException ex,
            HttpServletRequest request
    ) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.CONFLICT.value())
                .error("Conflict")
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    /**
     * Maneja: Errores de validación (@Valid en DTOs)
     * Retorna: 400 Bad Request
     *
     * Ejemplo: POST /api/events con nombre vacío
     *
     * Esta excepción se lanza automáticamente cuando:
     * - Un campo con @NotBlank está vacío
     * - Un campo con @Size excede el límite
     * - Un campo con @Future no es fecha futura
     * - etc.
     *
     * Devuelve TODOS los errores de validación, no solo el primero
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        // Extraer todos los errores de validación
        List<ErrorResponse.ValidationError> validationErrors = ex.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> {
                    String field = ((FieldError) error).getField();
                    String message = error.getDefaultMessage();
                    return ErrorResponse.ValidationError.builder()
                            .field(field)
                            .message(message)
                            .build();
                })
                .collect(Collectors.toList());

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Bad Request")
                .message("Error de validación en los datos enviados")
                .path(request.getRequestURI())
                .validationErrors(validationErrors)
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Maneja: Cualquier otra excepción no capturada
     * Retorna: 500 Internal Server Error
     *
     * Este es el "catch-all" para errores inesperados
     * En producción, aquí deberías:
     * - Loggear el error completo
     * - NO mostrar detalles técnicos al cliente
     * - Notificar al equipo de desarrollo
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex,
            HttpServletRequest request
    ) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Internal Server Error")
                .message("Ocurrió un error inesperado. Por favor, contacta al administrador.")
                .path(request.getRequestURI())
                .build();

        // En desarrollo, podrías incluir más detalles:
        // .message(ex.getMessage())

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}