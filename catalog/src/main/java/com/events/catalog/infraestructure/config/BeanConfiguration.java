package com.events.catalog.infraestructure.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de Beans de Spring
 *
 * @Configuration: Marca esta clase como fuente de configuración de Spring
 * @ComponentScan: Le dice a Spring dónde buscar componentes (@Service, @Component, etc.)
 *
 * ¿Por qué es necesario?
 * En arquitectura hexagonal, las capas están separadas.
 * Spring necesita saber explícitamente dónde buscar los componentes.
 *
 * Esta configuración escanea:
 * - domain.service (donde están los servicios)
 * - infrastructure.adapter (donde están los adaptadores)
 *
 * Así Spring puede:
 * 1. Detectar VenueService y EventService (@Service)
 * 2. Detectar VenueRepositoryAdapter y EventRepositoryAdapter (@Component)
 * 3. Inyectar las dependencias automáticamente
 */
@Configuration
@ComponentScan(basePackages = {
        "com.events.catalog.domain.service",
        "com.events.catalog.infraestructure.adapter"
})
public class BeanConfiguration {

    // No necesita métodos adicionales
    // La anotación @ComponentScan hace todo el trabajo
}
