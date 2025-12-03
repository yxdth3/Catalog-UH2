package com.events.catalog.infraestructure.adapter.out.adapter;

import com.events.catalog.domain.model.Event;
import com.events.catalog.domain.port.out.EventRepositoryPort;
import com.events.catalog.infraestructure.adapter.out.entity.EventEntity;
import com.events.catalog.infraestructure.adapter.out.repository.EventJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Adaptador de Repositorio: EventRepositoryAdapter
 *
 * Traduce entre el modelo de dominio (Event) y la entidad JPA (EventEntity)
 */
@Component
@RequiredArgsConstructor
public class EventRepositoryAdapter implements EventRepositoryPort {

    private final EventJpaRepository eventJpaRepository;

    @Override
    public Event save(Event event) {
        EventEntity entity = toEntity(event);
        EventEntity savedEntity = eventJpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Event> findById(Long id) {
        return eventJpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public Page<Event> findAll(Pageable pageable) {
        return eventJpaRepository.findAll(pageable)
                .map(this::toDomain);
    }

    @Override
    public Page<Event> findWithFilters(
            String city,
            String category,
            LocalDateTime startDate,
            Pageable pageable
    ) {
        return eventJpaRepository.findWithFilters(city, category, startDate, pageable)
                .map(this::toDomain);
    }

    @Override
    public boolean existsByName(String name) {
        return eventJpaRepository.existsByName(name);
    }

    @Override
    public boolean existsByNameAndIdNot(String name, Long id) {
        return eventJpaRepository.existsByNameAndIdNot(name, id);
    }

    @Override
    public void deleteById(Long id) {
        eventJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return eventJpaRepository.existsById(id);
    }

    // ==================== MÉTODOS DE CONVERSIÓN ====================

    /**
     * Convierte de Modelo de Dominio → Entidad JPA
     */
    private EventEntity toEntity(Event event) {
        return EventEntity.builder()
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

    /**
     * Convierte de Entidad JPA → Modelo de Dominio
     */
    private Event toDomain(EventEntity entity) {
        return Event.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .category(entity.getCategory())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .venueId(entity.getVenueId())
                .venueName(entity.getVenueName())
                .city(entity.getCity())
                .build();
    }
}