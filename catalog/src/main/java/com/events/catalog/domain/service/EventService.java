package com.events.catalog.domain.service;

import com.events.catalog.domain.model.Event;
import com.events.catalog.domain.model.Venue;
import com.events.catalog.domain.port.in.CreateEventUseCase;
import com.events.catalog.domain.port.in.FindEventUseCase;
import com.events.catalog.domain.port.out.EventRepositoryPort;
import com.events.catalog.domain.port.out.VenueRepositoryPort;
import com.events.catalog.infraestructure.exception.DuplicateException;
import com.events.catalog.infraestructure.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class EventService implements CreateEventUseCase, FindEventUseCase {

    private final EventRepositoryPort eventRepository;
    private final VenueRepositoryPort venueRepository;


    @Override
    public Event createEvent(Event event) {
        // Validar que no exista un evento con el mismo nombre
        if (eventRepository.existsByName(event.getName())) {
            throw new DuplicateException(
                    "Ya existe un evento con el nombre: " + event.getName()
            );
        }

        // Validar que el venue existe y obtener sus datos
        Venue venue = venueRepository.findById(event.getId())
                .orElseThrow(() -> new NotFoundException(
                        "Venue no encontrado con ID: " + event.getVenueId()
                ));

        // Enriquecer el evento con datos del venue
        event.setVenueName(venue.getName());
        event.setCity(venue.getLocation());

        // Guardar y retornar
        return eventRepository.save(event);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Event> findAll(Pageable pageable) {
        return eventRepository.findAll(pageable);
    }


    @Override
    @Transactional(readOnly = true)
    public Page<Event> findWithFilters(
            String city,
            String category,
            LocalDateTime startDate,
            Pageable pageable
    ) {
        return eventRepository.findWithFilters(city, category, startDate, pageable);
    }

    @Override
    public Event updateEvent(Long id, Event event) {
        // Verificar que existe
        if (!eventRepository.existsById(id)) {
            throw new NotFoundException("Evento no encontrado con ID: " + id);
        }

        // Verificar nombre único (excepto el mismo evento)
        if (eventRepository.existsByNameAndIdNot(event.getName(), id)) {
            throw new DuplicateException(
                    "Ya existe otro evento con el nombre: " + event.getName()
            );
        }

        // Validar venue si cambió
        if (event.getVenueId() != null) {
            Venue venue = venueRepository.findById(event.getId())
                    .orElseThrow(() -> new NotFoundException(
                            "Venue no encontrado con ID: " + event.getVenueId()
                    ));

            event.setVenueName(venue.getName());
            event.setCity(venue.getLocation());
        }

        event.setId(id);
        return eventRepository.save(event);
    }

    @Override
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new NotFoundException("Evento no encontrado con ID: " + id);
        }

        eventRepository.deleteById(id);
    }
}
