package com.events.catalog.domain.port.in;

import com.events.catalog.domain.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.Optional;

public interface FindEventUseCase {

    Optional<Event> findById(Long id);
    Page<Event> findAll(Pageable pageable);
    Page<Event> findWithFilters(
            String city,
            String category,
            LocalDateTime startDate,
            Pageable pageable
    );
    Event updateEvent(Long id, Event event);
    void deleteEvent(Long id);
}
