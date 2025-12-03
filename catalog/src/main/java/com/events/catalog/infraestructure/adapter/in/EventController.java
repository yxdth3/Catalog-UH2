package com.events.catalog.infraestructure.adapter.in;

import com.events.catalog.application.dto.request.CreateEventRequest;
import com.events.catalog.application.dto.response.EventResponse;
import com.events.catalog.application.dto.response.PageResponse;
import com.events.catalog.application.mapper.EventMapper;
import com.events.catalog.domain.model.Event;
import com.events.catalog.domain.port.in.CreateEventUseCase;
import com.events.catalog.domain.port.in.FindEventUseCase;
import com.events.catalog.infraestructure.exception.NotFoundException;
import com.events.catalog.infraestructure.exception.NotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

/**
 * Controlador REST: EventController
 *
 * Expone los endpoints de la API para gestionar eventos.
 * Incluye filtros avanzados por ciudad, categoría y fecha.
 */
@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final CreateEventUseCase createEventUseCase;
    private final FindEventUseCase findEventUseCase;
    private final EventMapper eventMapper;

    /**
     * POST /api/events
     * Crea un nuevo evento
     */
    @PostMapping
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody CreateEventRequest request
    ) {
        Event event = eventMapper.toDomain(request);
        Event createdEvent = createEventUseCase.createEvent(event);
        EventResponse response = eventMapper.toResponse(createdEvent);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/events/{id}
     * Obtiene un evento por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<EventResponse> getEventById(@PathVariable Long id) {
        Event event = findEventUseCase.findById(id)
                .orElseThrow(() -> new NotFoundException("Evento no encontrado con ID: " + id));

        EventResponse response = eventMapper.toResponse(event);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/events
     * Lista eventos con filtros opcionales
     *
     * FILTROS DISPONIBLES:
     * - city: Filtra por ciudad (ej: ?city=Cali)
     * - category: Filtra por categoría (ej: ?category=Concierto)
     * - startDate: Filtra eventos desde esta fecha (ej: ?startDate=2024-12-01T00:00:00)
     *
     * PAGINACIÓN:
     * - page: Número de página (empieza en 0)
     * - size: Elementos por página
     * - sort: Ordenamiento (ej: ?sort=startDate,desc)
     *
     * EJEMPLOS DE USO:
     * GET /api/events
     * GET /api/events?city=Cali
     * GET /api/events?category=Concierto&page=1&size=20
     * GET /api/events?city=Cali&category=Deportes&startDate=2024-12-01T00:00:00
     * GET /api/events?sort=startDate,desc&size=5
     *
     * @RequestParam(required = false): Hace que el parámetro sea opcional
     * @DateTimeFormat: Define el formato esperado para fechas
     *
     * @param city Ciudad (opcional)
     * @param category Categoría (opcional)
     * @param startDate Fecha desde (opcional)
     * @param pageable Configuración de paginación
     * @return Página de eventos filtrados
     */
    @GetMapping
    public ResponseEntity<PageResponse<EventResponse>> getEvents(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String category,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @PageableDefault(page = 0, size = 10, sort = "startDate") Pageable pageable
    ) {
        Page<Event> eventPage;

        // Si hay algún filtro, usar búsqueda con filtros
        if (city != null || category != null || startDate != null) {
            eventPage = findEventUseCase.findWithFilters(city, category, startDate, pageable);
        } else {
            // Si no hay filtros, obtener todos
            eventPage = findEventUseCase.findAll(pageable);
        }

        // Convertir a DTOs
        Page<EventResponse> responsePage = eventPage.map(eventMapper::toResponse);

        // Crear respuesta paginada
        PageResponse<EventResponse> pageResponse = PageResponse.<EventResponse>builder()
                .content(responsePage.getContent())
                .pageNumber(responsePage.getNumber())
                .pageSize(responsePage.getSize())
                .totalElements(responsePage.getTotalElements())
                .totalPages(responsePage.getTotalPages())
                .last(responsePage.isLast())
                .first(responsePage.isFirst())
                .build();

        return ResponseEntity.ok(pageResponse);
    }

    /**
     * PUT /api/events/{id}
     * Actualiza un evento existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<EventResponse> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody CreateEventRequest request
    ) {
        Event event = eventMapper.toDomain(request);
        Event updatedEvent = findEventUseCase.updateEvent(id, event);
        EventResponse response = eventMapper.toResponse(updatedEvent);

        return ResponseEntity.ok(response);
    }

    /**
     * DELETE /api/events/{id}
     * Elimina un evento
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        findEventUseCase.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }
}
