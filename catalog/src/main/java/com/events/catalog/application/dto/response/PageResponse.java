package com.events.catalog.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * DTO de Response: Página paginada
 *
 * Envuelve los resultados paginados con metadata útil.
 *
 * Ejemplo de JSON generado:
 * {
 *   "content": [...],
 *   "pageNumber": 0,
 *   "pageSize": 10,
 *   "totalElements": 45,
 *   "totalPages": 5,
 *   "last": false
 * }
 *
 * @param <T> Tipo de contenido (VenueResponse, EventResponse, etc.)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    /**
     * Lista de elementos de la página actual
     */
    private List<T> content;

    /**
     * Número de página actual (empieza en 0)
     */
    private int pageNumber;

    /**
     * Tamaño de la página (cantidad de elementos por página)
     */
    private int pageSize;

    /**
     * Total de elementos en todas las páginas
     */
    private long totalElements;

    /**
     * Total de páginas
     */
    private int totalPages;

    /**
     * ¿Es la última página?
     */
    private boolean last;

    /**
     * ¿Es la primera página?
     */
    private boolean first;
}