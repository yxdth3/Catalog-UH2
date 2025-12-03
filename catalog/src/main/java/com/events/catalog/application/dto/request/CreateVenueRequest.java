package com.events.catalog.application.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de Request: Crear Venue
 *
 * Este objeto representa los datos que llegan desde el cliente (frontend)
 * cuando quiere crear un nuevo venue.
 *
 * VALIDACIONES CON JAKARTA VALIDATION:
 * @NotBlank: El campo no puede estar vacío ni ser null
 * @Size: Define longitud mínima y máxima
 * @Min: Define valor mínimo para números
 *
 * ¿Por qué usamos DTOs en lugar del modelo de dominio?
 * - Separación de responsabilidades
 * - El cliente no necesita saber todos los campos internos
 * - Podemos validar antes de llegar al dominio
 * - Evitamos exponer la estructura interna
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateVenueRequest {

    /**
     * Nombre del venue
     * Validaciones:
     * - No puede estar vacío
     * - Mínimo 3 caracteres
     * - Máximo 200 caracteres
     */
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 200, message = "El nombre debe tener entre 3 y 200 caracteres")
    private String name;

    /**
     * Ubicación del venue
     */
    @NotBlank(message = "La ubicación es obligatoria")
    @Size(min = 3, max = 300, message = "La ubicación debe tener entre 3 y 300 caracteres")
    private String location;

    /**
     * Capacidad máxima
     * Debe ser al menos 1 persona
     */
    @Min(value = 1, message = "La capacidad debe ser al menos 1")
    private Integer capacity;

    /**
     * Descripción (opcional)
     */
    @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
    private String description;
}
