package com.events.catalog.infraestructure.adapter.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA: VenueEntity
 *
 * Representa la tabla "venues" en la base de datos H2.
 *
 * ANOTACIONES JPA:
 * @Entity: Marca esta clase como una entidad de base de datos
 * @Table: Define el nombre de la tabla
 * @Id: Marca el campo como clave primaria
 * @GeneratedValue: Genera el ID automáticamente
 * @Column: Configura las características de la columna
 *
 * ¿Por qué separar esto del modelo de dominio?
 * - El dominio no debe conocer detalles de JPA
 * - Podemos cambiar la BD sin tocar la lógica de negocio
 * - Mejor separación de responsabilidades
 */
@Entity
@Table(name = "venues")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VenueEntity {

    /**
     * ID auto-generado por la base de datos
     * IDENTITY: Usa auto-increment de la BD
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del venue
     * - No puede ser null
     * - Debe ser único en toda la tabla
     * - Máximo 200 caracteres
     */
    @Column(name = "name", nullable = false, unique = true, length = 200)
    private String name;

    /**
     * Ubicación del venue
     * - No puede ser null
     * - Máximo 300 caracteres
     */
    @Column(name = "location", nullable = false, length = 300)
    private String location;

    /**
     * Capacidad máxima de personas
     */
    @Column(name = "capacity")
    private Integer capacity;

    /**
     * Descripción del venue
     * - Puede ser null
     * - Texto largo (hasta 1000 caracteres)
     */
    @Column(name = "description", length = 1000)
    private String description;
}