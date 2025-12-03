package com.events.catalog.infraestructure.adapter.in;

import com.events.catalog.application.dto.request.CreateVenueRequest;
import com.events.catalog.application.dto.response.PageResponse;
import com.events.catalog.application.dto.response.VenueResponse;
import com.events.catalog.application.mapper.VenueMapper;
import com.events.catalog.domain.model.Venue;
import com.events.catalog.domain.port.in.CreateVenueUseCase;
import com.events.catalog.domain.port.in.FindVenueUseCase;
import com.events.catalog.infraestructure.exception.NotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST: VenueController
 *
 * Expone los endpoints de la API para gestionar venues.
 *
 * ANOTACIONES SPRING:
 * @RestController: Marca esta clase como controlador REST
 * @RequestMapping: Define la ruta base (/api/venues)
 * @RequiredArgsConstructor: Lombok genera constructor para inyección
 *
 * ARQUITECTURA HEXAGONAL:
 * El controlador es un ADAPTADOR DE ENTRADA (puerto in)
 * - Recibe peticiones HTTP
 * - Convierte DTOs → Dominio (usando mapper)
 * - Llama a los casos de uso (puertos in)
 * - Convierte Dominio → DTOs
 * - Devuelve respuestas HTTP
 */
@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {

    private final CreateVenueUseCase createVenueUseCase;
    private final FindVenueUseCase findVenueUseCase;
    private final VenueMapper venueMapper;

    /**
     * POST /api/venues
     * Crea un nuevo venue
     *
     * @Valid: Activa las validaciones del DTO (@NotBlank, @Size, etc.)
     * Si las validaciones fallan, Spring lanza MethodArgumentNotValidException
     * que será capturada por el GlobalExceptionHandler
     *
     * @param request DTO con datos del venue
     * @return 201 Created con el venue creado
     */
    @PostMapping
    public ResponseEntity<VenueResponse> createVenue(
            @Valid @RequestBody CreateVenueRequest request
    ) {
        // 1. Convertir DTO → Dominio
        Venue venue = venueMapper.toDomain(request);

        // 2. Ejecutar caso de uso
        Venue createdVenue = createVenueUseCase.createVenue(venue);

        // 3. Convertir Dominio → DTO
        VenueResponse response = venueMapper.toResponse(createdVenue);

        // 4. Retornar 201 Created
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/venues/{id}
     * Obtiene un venue por ID
     *
     * @PathVariable: Extrae el {id} de la URL
     *
     * @param id ID del venue
     * @return 200 OK con el venue, o 404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<VenueResponse> getVenueById(@PathVariable Long id) {
        Venue venue = findVenueUseCase.findById(id)
                .orElseThrow(() -> new NotFoundException("Venue no encontrado con ID: " + id));

        VenueResponse response = venueMapper.toResponse(venue);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/venues?page=0&size=10&sort=name,asc
     * Lista todos los venues con paginación
     *
     * @PageableDefault: Define valores por defecto si no se especifican
     * - page: 0 (primera página)
     * - size: 10 (10 elementos por página)
     * - sort: name,asc (ordenado por nombre ascendente)
     *
     * Parámetros de query opcionales:
     * - page: número de página (empieza en 0)
     * - size: cantidad de elementos por página
     * - sort: campo,dirección (ej: name,asc o location,desc)
     *
     * Ejemplo: GET /api/venues?page=1&size=20&sort=name,desc
     *
     * @param pageable Configuración de paginación
     * @return 200 OK con página de venues
     */
    @GetMapping
    public ResponseEntity<PageResponse<VenueResponse>> getAllVenues(
            @PageableDefault(page = 0, size = 10, sort = "name") Pageable pageable
    ) {
        // 1. Obtener página de venues del dominio
        Page<Venue> venuePage = findVenueUseCase.findAll(pageable);

        // 2. Convertir cada venue a DTO
        Page<VenueResponse> responsePage = venuePage.map(venueMapper::toResponse);

        // 3. Crear respuesta paginada con metadata
        PageResponse<VenueResponse> pageResponse = PageResponse.<VenueResponse>builder()
                .content(responsePage.getContent())
                .pageNumber(responsePage.getNumber())
                .pageSize(responsePage.getSize())
                .totalElements(responsePage.getTotalElements())
                .totalPages(responsePage.getTotalPages())
                .last(responsePage.isLast())
                .first(responsePage.isFirst())
                .build();

        return ResponseEntity.ok(pageResponse);
    }

    /**
     * PUT /api/venues/{id}
     * Actualiza un venue existente
     *
     * @param id ID del venue a actualizar
     * @param request Nuevos datos del venue
     * @return 200 OK con el venue actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<VenueResponse> updateVenue(
            @PathVariable Long id,
            @Valid @RequestBody CreateVenueRequest request
    ) {
        Venue venue = venueMapper.toDomain(request);
        Venue updatedVenue = findVenueUseCase.updateVenue(id, venue);
        VenueResponse response = venueMapper.toResponse(updatedVenue);

        return ResponseEntity.ok(response);
    }

    /**
     * DELETE /api/venues/{id}
     * Elimina un venue
     *
     * @param id ID del venue a eliminar
     * @return 204 No Content (eliminación exitosa)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVenue(@PathVariable Long id) {
        findVenueUseCase.deleteVenue(id);
        return ResponseEntity.noContent().build();
    }
}