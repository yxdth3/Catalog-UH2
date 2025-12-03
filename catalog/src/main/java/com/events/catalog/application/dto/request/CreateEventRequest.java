package com.events.catalog.application.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO de Request: Crear Evento
 *
 * Validaciones específicas para eventos
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateEventRequest {

    /**
     * Nombre del evento
     * Debe ser único en el sistema
     */
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 200, message = "El nombre debe tener entre 3 y 200 caracteres")
    private String name;

    /**
     * Descripción del evento
     */
    @Size(max = 2000, message = "La descripción no puede exceder 2000 caracteres")
    private String description;

    /**
     * Categoría del evento
     * Ejemplos: Concierto, Teatro, Deportes, Conferencia
     */
    @NotBlank(message = "La categoría es obligatoria")
    @Size(min = 3, max = 100, message = "La categoría debe tener entre 3 y 100 caracteres")
    private String category;

    /**
     * Fecha de inicio
     *
     * @Future: La fecha debe ser en el futuro
     * Esto asegura que no se creen eventos del pasado
     */
    @NotNull(message = "La fecha de inicio es obligatoria")
    @Future(message = "La fecha de inicio debe ser en el futuro")
    private LocalDateTime startDate;

    /**
     * Fecha de fin
     *
     * Nota: La validación de que endDate > startDate
     * se hará en el servicio, ya que requiere comparar dos campos
     */
    @NotNull(message = "La fecha de fin es obligatoria")
    private LocalDateTime endDate;

    /**
     * ID del venue donde se realizará el evento
     */
    @NotNull(message = "El venue es obligatorio")
    private Long venueId;
}
