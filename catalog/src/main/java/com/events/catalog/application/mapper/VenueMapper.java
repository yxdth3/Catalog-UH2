package com.events.catalog.application.mapper;

import com.events.catalog.application.dto.request.CreateVenueRequest;
import com.events.catalog.application.dto.response.VenueResponse;
import com.events.catalog.domain.model.Venue;
import org.springframework.stereotype.Component;

/**
 * Mapper: Convierte entre DTOs y modelo de Dominio para Venue
 *
 * PATRÓN MAPPER:
 * Separa la representación externa (DTOs) de la interna (Dominio)
 *
 * ¿Por qué es importante?
 * - El dominio no conoce los DTOs de la API
 * - Podemos cambiar la API sin tocar el dominio
 * - Facilita el testing
 *
 * @Component: Lo marca como bean de Spring para inyección
 */
@Component
public class VenueMapper {

    /**
     * Convierte Request DTO → Modelo de Dominio
     *
     * Usado al CREAR o ACTUALIZAR un venue
     *
     * @param request DTO con datos del cliente
     * @return Modelo de dominio listo para lógica de negocio
     */
    public Venue toDomain(CreateVenueRequest request) {
        return Venue.builder()
                .name(request.getName())
                .location(request.getLocation())
                .capacity(request.getCapacity())
                .description(request.getDescription())
                .build();
    }

    /**
     * Convierte Modelo de Dominio → Response DTO
     *
     * Usado al DEVOLVER datos al cliente
     *
     * @param venue Modelo de dominio
     * @return DTO para enviar al cliente
     */
    public VenueResponse toResponse(Venue venue) {
        return VenueResponse.builder()
                .id(venue.getId())
                .name(venue.getName())
                .location(venue.getLocation())
                .capacity(venue.getCapacity())
                .description(venue.getDescription())
                .build();
    }
}
