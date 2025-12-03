package com.events.catalog.domain.service;

import com.events.catalog.domain.model.Venue;
import com.events.catalog.domain.port.in.CreateVenueUseCase;
import com.events.catalog.domain.port.in.FindVenueUseCase;
import com.events.catalog.domain.port.out.VenueRepositoryPort;
import com.events.catalog.infraestructure.exception.DuplicateException;
import com.events.catalog.infraestructure.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class VenueService implements CreateVenueUseCase, FindVenueUseCase {


    private final VenueRepositoryPort venueRepository;
    @Override
    public Venue createVenue(Venue venue) {
        // Validar que no exista un venue con el mismo nombre
        if (venueRepository.existsByName(venue.getName())) {
            throw new DuplicateException(
                    "Ya existe un venue con el nombre: " + venue.getName()
            );
        }

        // Guardar y retornar
        return venueRepository.save(venue);
    }

    /**
     * Busca un venue por ID
     */
    @Override
    @Transactional(readOnly = true) // Optimización: solo lectura
    public Optional<Venue> findById(Long id) {
        return venueRepository.findById(id);
    }

    /**
     * Lista todos los venues con paginación
     */
    @Override
    @Transactional(readOnly = true)
    public Page<Venue> findAll(Pageable pageable) {
        return venueRepository.findAll(pageable);
    }

    /**
     * Actualiza un venue existente
     *
     * REGLAS DE NEGOCIO:
     * 1. El venue debe existir
     * 2. El nuevo nombre debe ser único (excepto el mismo venue)
     */
    @Override
    public Venue updateVenue(Long id, Venue venue) {
        // Verificar que existe
        if (!venueRepository.existsById(id)) {
            throw new NotFoundException("Venue no encontrado con ID: " + id);
        }

        // Verificar nombre único (excepto el mismo venue)
        if (venueRepository.existsByNameAndIdNot(venue.getName(), id)) {
            throw new DuplicateException(
                    "Ya existe otro venue con el nombre: " + venue.getName()
            );
        }

        // Establecer el ID y guardar
        venue.setId(id);
        return venueRepository.save(venue);
    }

    /**
     * Elimina un venue
     */
    @Override
    public void deleteVenue(Long id) {
        if (!venueRepository.existsById(id)) {
            throw new NotFoundException("Venue no encontrado con ID: " + id);
        }

        venueRepository.deleteById(id);
    }
}