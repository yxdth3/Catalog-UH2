package com.events.catalog.infraestructure.adapter.out.repository;

import com.events.catalog.infraestructure.adapter.out.entity.EventEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;

/**
 * Repositorio JPA para EventEntity
 *
 * Incluye métodos de consulta con filtros opcionales
 */
@Repository
public interface EventJpaRepository extends JpaRepository<EventEntity, Long> {

    /**
     * Verifica si existe un evento con ese nombre
     */
    boolean existsByName(String name);

    /**
     * Verifica si existe un evento con ese nombre, excluyendo un ID
     */
    boolean existsByNameAndIdNot(String name, Long id);

    /**
     * Busca eventos con filtros opcionales
     *
     * @Query: Permite escribir consultas JPQL personalizadas
     *
     * JPQL (Java Persistence Query Language):
     * - Similar a SQL pero trabaja con objetos Java
     * - "e" es un alias para EventEntity
     * - Los parámetros con (:city, :category) son opcionales
     *
     * ¿Por qué este query complejo?
     * - Permite que cada filtro sea OPCIONAL (puede ser null)
     * - Si un parámetro es null, esa parte del WHERE se ignora
     * - Muy útil para búsquedas flexibles
     *
     * Ejemplo de uso:
     * - findWithFilters("Cali", null, null, pageable) → Solo filtra por ciudad
     * - findWithFilters(null, "Concierto", null, pageable) → Solo filtra por categoría
     * - findWithFilters("Cali", "Concierto", fecha, pageable) → Usa todos los filtros
     */
    @Query("""
        SELECT e FROM EventEntity e
        WHERE (:city IS NULL OR e.city = :city)
        AND (:category IS NULL OR e.category = :category)
        AND (:startDate IS NULL OR e.startDate >= :startDate)
        """)
    Page<EventEntity> findWithFilters(
            @Param("city") String city,
            @Param("category") String category,
            @Param("startDate") LocalDateTime startDate,
            Pageable pageable
    );
}