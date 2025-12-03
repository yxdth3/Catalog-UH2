package com.events.catalog.domain.port.in;

import com.events.catalog.domain.model.Venue;

public interface CreateVenueUseCase {
    Venue createVenue(Venue venue);
}
