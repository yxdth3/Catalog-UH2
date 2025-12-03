package com.events.catalog.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Venue {

    private Long id;
    private String name;
    private String location;
    private Integer capacity;
    private String description;
}
