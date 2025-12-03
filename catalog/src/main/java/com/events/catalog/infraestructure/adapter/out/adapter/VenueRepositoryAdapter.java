package com.events.catalog.infraestructure.adapter.out.adapter;

import com.events.catalog.domain.model.Venue;
import com.events.catalog.domain.port.out.VenueRepositoryPort;
import com.events.catalog.infraestructure.adapter.out.entity.VenueEntity;
import com.events.catalog.infraestructure.adapter.out.repository.VenueJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import java.util.Optional;

/**
 * Adaptador de Repositorio: VenueRepositoryAdapter
 *
 * PATRÓN ADAPTADOR:
 * Convierte entre el modelo de dominio (Venue) y la entidad JPA (VenueEntity)
 *
 * ¿Por qué es necesario?
 * - El dominio usa objetos puros (Venue)
 * - JPA usa entidades con anotaciones (VenueEntity)
 * - El adaptador traduce entre ambos mundos
 *
 * @Component: Lo marca como un bean de Spring
 * @RequiredArgsConstructor: Lombok genera el constructor
 */
@Component
@RequiredArgsConstructor
public class VenueRepositoryAdapter implements VenueRepositoryPort {

    /**
     * Repositorio JPA real que hace las operaciones de BD
     */
    private final VenueJpaRepository venueJpaRepository;

    /**
     * Guarda un venue
     *
     * FLUJO:
     * 1. Convierte Venue (dominio) → VenueEntity (JPA)
     * 2. Guarda en la BD usando JPA
     * 3. Convierte VenueEntity → Venue (dominio)
     */
    @Override
    public Venue save(Venue venue) {
        VenueEntity entity = toEntity(venue);
        VenueEntity savedEntity = venueJpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Venue> findById(Long id) {
        return venueJpaRepository.findById(id)
                .map(this::toDomain); // Convierte cada entidad encontrada a dominio
    }

    @Override
    public Page<Venue> findAll(Pageable pageable) {
        return venueJpaRepository.findAll(pageable)
                .map(this::toDomain); // Convierte cada entidad de la página
    }

    @Override
    public boolean existsByName(String name) {
        return venueJpaRepository.existsByName(name);
    }

    @Override
    public boolean existsByNameAndIdNot(String name, Long id) {
        return venueJpaRepository.existsByNameAndIdNot(name, id);
    }

    @Override
    public void deleteById(Long id) {
        venueJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return venueJpaRepository.existsById(id);
    }

    // ==================== MÉTODOS DE CONVERSIÓN ====================

    /**
     * Convierte de Modelo de Dominio → Entidad JPA
     *
     * Usamos el patrón Builder de Lombok para construcción limpia
     */
    private VenueEntity toEntity(Venue venue) {
        return VenueEntity.builder()
                .id(venue.getId())
                .name(venue.getName())
                .location(venue.getLocation())
                .capacity(venue.getCapacity())
                .description(venue.getDescription())
                .build();
    }

    /**
     * Convierte de Entidad JPA → Modelo de Dominio
     */
    private Venue toDomain(VenueEntity entity) {
        return Venue.builder()
                .id(entity.getId())
                .name(entity.getName())
                .location(entity.getLocation())
                .capacity(entity.getCapacity())
                .description(entity.getDescription())
                .build();
    }
}