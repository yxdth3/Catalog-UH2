package com.events.catalog.domain.port.out;

import com.events.catalog.domain.model.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface VenueRepositoryPort {
    Venue save(Venue venue);

    Optional<Venue> findById(Long id);
    Page<Venue> findAll(Pageable pageable);
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
    void deleteById(Long id);
    boolean existsById(Long id);
}
