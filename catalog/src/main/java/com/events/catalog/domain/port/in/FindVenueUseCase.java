package com.events.catalog.domain.port.in;

import com.events.catalog.domain.model.Venue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface FindVenueUseCase {

    Optional<Venue> findById(Long id);
    Page<Venue> findAll(Pageable pageable);
    Venue updateVenue(Long id, Venue venue);
    void deleteVenue(Long id);
}
