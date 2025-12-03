package com.events.catalog.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de Response: Venue
 *
 * Este objeto representa cómo se envía un venue al cliente.
 *
 * ¿Por qué crear un DTO de respuesta?
 * - Control total sobre qué datos se exponen
 * - Independencia del modelo de dominio
 * - Podemos agregar campos calculados o formateados
 * - Facilita versionado de API
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VenueResponse {

    private Long id;
    private String name;
    private String location;
    private Integer capacity;
    private String description;
}
