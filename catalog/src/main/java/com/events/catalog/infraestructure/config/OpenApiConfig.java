package com.events.catalog.infraestructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

/**
 * Configuración de OpenAPI/Swagger
 *
 * Genera documentación interactiva de la API automáticamente.
 *
 * Acceder en: http://localhost:8080/swagger-ui/index.html
 *
 * VENTAJAS DE SWAGGER:
 * - Documentación automática de todos los endpoints
 * - Interfaz web para probar la API sin Postman
 * - Muestra esquemas de request/response
 * - Muestra validaciones y códigos de error
 * - Ideal para compartir con frontend o clientes
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Event Catalog API")
                        .version("1.0.0")
                        .description("""
                    API REST para gestión de eventos y venues con arquitectura hexagonal.
                    
                    **Características:**
                    - CRUD completo de eventos y venues
                    - Paginación y ordenamiento
                    - Filtros avanzados (ciudad, categoría, fecha)
                    - Validaciones automáticas
                    - Manejo de errores centralizado
                    - Persistencia con H2 Database
                    
                    **Códigos de respuesta:**
                    - 200: OK - Operación exitosa
                    - 201: Created - Recurso creado
                    - 204: No Content - Eliminación exitosa
                    - 400: Bad Request - Error de validación
                    - 404: Not Found - Recurso no encontrado
                    - 409: Conflict - Recurso duplicado
                    - 500: Internal Server Error - Error del servidor
                    """)
                        .contact(new Contact()
                                .name("Tu Nombre")
                                .email("tu@email.com")
                                .url("https://github.com/tu-usuario"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor de desarrollo")));
    }
}