package com.events.catalog.infraestructure.adapter.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Entidad JPA: EventEntity
 *
 * Representa la tabla "events" en la base de datos H2.
 *
 * Esta entidad tiene una relación con VenueEntity,
 * pero NO usamos @ManyToOne para mantener el dominio desacoplado.
 * En su lugar, guardamos solo el venueId.
 */
@Entity
@Table(name = "events", indexes = {
        @Index(name = "idx_event_city", columnList = "city"),
        @Index(name = "idx_event_category", columnList = "category"),
        @Index(name = "idx_event_start_date", columnList = "start_date")
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del evento - debe ser único
     */
    @Column(name = "name", nullable = false, unique = true, length = 200)
    private String name;

    /**
     * Descripción detallada del evento
     */
    @Column(name = "description", length = 2000)
    private String description;

    /**
     * Categoría del evento (Concierto, Teatro, Deportes, etc.)
     * Indexada para búsquedas rápidas
     */
    @Column(name = "category", nullable = false, length = 100)
    private String category;

    /**
     * Fecha y hora de inicio
     * Indexada para búsquedas por fecha
     */
    @Column(name = "start_date", nullable = false)
    private LocalDateTime startDate;

    /**
     * Fecha y hora de fin
     */
    @Column(name = "end_date", nullable = false)
    private LocalDateTime endDate;

    /**
     * ID del venue donde se realiza el evento
     * NO usamos @ManyToOne para mantener independencia
     */
    @Column(name = "venue_id", nullable = false)
    private Long venueId;

    /**
     * Nombre del venue (desnormalizado para consultas rápidas)
     * Evita JOINs innecesarios
     */
    @Column(name = "venue_name", nullable = false, length = 200)
    private String venueName;

    /**
     * Ciudad del evento (tomada del venue)
     * Indexada para filtrar eventos por ciudad
     */
    @Column(name = "city", nullable = false, length = 100)
    private String city;
}