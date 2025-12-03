package com.events.catalog.application.mapper;

import com.events.catalog.application.dto.request.CreateEventRequest;
import com.events.catalog.application.dto.response.EventResponse;
import com.events.catalog.domain.model.Event;
import org.springframework.stereotype.Component;

/**
 * Mapper: Convierte entre DTOs y modelo de Dominio para Event
 */
@Component
public class EventMapper {

    /**
     * Convierte Request DTO → Modelo de Dominio
     *
     * @param request DTO con datos del cliente
     * @return Modelo de dominio
     */
    public Event toDomain(CreateEventRequest request) {
        return Event.builder()
                .name(request.getName())
                .description(request.getDescription())
                .category(request.getCategory())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .venueId(request.getVenueId())
                .build();
    }

    /**
     * Convierte Modelo de Dominio → Response DTO
     *
     * @param event Modelo de dominio
     * @return DTO para enviar al cliente
     */
    public EventResponse toResponse(Event event) {
        return EventResponse.builder()
                .id(event.getId())
                .name(event.getName())
                .description(event.getDescription())
                .category(event.getCategory())
                .startDate(event.getStartDate())
                .endDate(event.getEndDate())
                .venueId(event.getVenueId())
                .venueName(event.getVenueName())
                .city(event.getCity())
                .build();
    }
}