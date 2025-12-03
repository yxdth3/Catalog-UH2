package com.events.catalog.infraestructure.adapter.out.repository;

import com.events.catalog.infraestructure.adapter.out.entity.VenueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para VenueEntity
 *
 * ¿Qué hace JpaRepository?
 * Spring Data JPA genera automáticamente la implementación
 * de métodos como save(), findById(), findAll(), delete(), etc.
 *
 * Solo necesitas declarar métodos adicionales con nombres especiales
 * y Spring los implementa automáticamente usando "query methods".
 *
 * Ejemplo: existsByName() se traduce automáticamente a:
 * "SELECT COUNT(*) > 0 FROM venues WHERE name = ?"
 */
@Repository
public interface VenueJpaRepository extends JpaRepository<VenueEntity, Long> {

    /**
     * Verifica si existe un venue con ese nombre
     *
     * Spring genera automáticamente:
     * SELECT EXISTS(SELECT 1 FROM venues WHERE name = ?)
     *
     * @param name Nombre a buscar
     * @return true si existe, false si no
     */
    boolean existsByName(String name);

    /**
     * Verifica si existe un venue con ese nombre, excluyendo un ID
     *
     * Útil para validar al actualizar (el venue puede mantener su propio nombre)
     *
     * Spring genera:
     * SELECT EXISTS(SELECT 1 FROM venues WHERE name = ? AND id != ?)
     *
     * @param name Nombre a buscar
     * @param id ID a excluir
     * @return true si existe otro venue con ese nombre
     */
    boolean existsByNameAndIdNot(String name, Long id);
}
