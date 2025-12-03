package com.events.catalog.domain.port.out;

import com.events.catalog.domain.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.Optional;

public interface EventRepositoryPort {

    Event save(Event event);
    Optional<Event> findById(Long id);
    Page<Event> findAll(Pageable pageable);
    Page<Event> findWithFilters(
            String city,
            String category,
            LocalDateTime startDate,
            Pageable pageable
    );
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, Long id);
    void deleteById(Long id);
    boolean existsById(Long id);
}
