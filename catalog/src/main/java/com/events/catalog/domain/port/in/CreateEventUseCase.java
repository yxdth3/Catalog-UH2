package com.events.catalog.domain.port.in;

import com.events.catalog.domain.model.Event;

public interface CreateEventUseCase {
    Event createEvent(Event event);
}
