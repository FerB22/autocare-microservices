package com.autocare.hr_service.controller;

import com.autocare.hr_service.dto.MecanicoRequestDTO;
import com.autocare.hr_service.model.Mecanico;
import com.autocare.hr_service.service.MecanicoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

// Controlador REST para la entidad Mecanico.
@Tag(name = "Mecánicos", description = "Gestión de mecánicos del taller")
@RestController
@RequestMapping("/mecanicos")
public class MecanicoController {

    // Servicio encargado de la lógica de negocio de mecánicos.
    private final MecanicoService mecanicoService;

    // Constructor con inyección de dependencias del servicio.
    public MecanicoController(MecanicoService mecanicoService) {
        this.mecanicoService = mecanicoService;
    }

    // Listar todos los mecánicos registrados.
    @Operation(summary = "Listar todos los mecánicos")
    @GetMapping
    public ResponseEntity<List<Mecanico>> listar() {
        return ResponseEntity.ok(mecanicoService.listarTodos());
    }

    // Obtener un mecánico por su identificador.
    @Operation(summary = "Obtener por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Object> buscarPorId(@PathVariable String id) {
        Optional<Mecanico> resultado = mecanicoService.buscarPorId(id);

        if (resultado.isPresent()) {
            return ResponseEntity.ok(resultado.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Mecánico no encontrado con ID: " + id));
    }

    // Listar solo los mecánicos que están disponibles.
    @Operation(summary = "Listar mecánicos disponibles")
    @GetMapping("/disponibles")
    public ResponseEntity<List<Mecanico>> listarDisponibles() {
        return ResponseEntity.ok(mecanicoService.buscarDisponibles());
    }

    // Buscar mecánicos por especialidad.
    @Operation(summary = "Buscar por especialidad")
    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<Mecanico>> buscarPorEspecialidad(@PathVariable String especialidad) {
        return ResponseEntity.ok(mecanicoService.buscarPorEspecialidad(especialidad));
    }

    // Buscar mecánicos disponibles en una especialidad concreta.
    @Operation(summary = "Buscar disponibles por especialidad")
    @GetMapping("/disponibles/{especialidad}")
    public ResponseEntity<List<Mecanico>> disponiblesPorEspecialidad(@PathVariable String especialidad) {
        return ResponseEntity.ok(mecanicoService.buscarDisponiblesPorEspecialidad(especialidad));
    }

    // Crear un nuevo mecánico a partir de los datos recibidos.
    @Operation(summary = "Crear nuevo mecánico")
    @PostMapping
    public ResponseEntity<Object> crear(@Valid @RequestBody MecanicoRequestDTO dto) {
        try {
            Mecanico mecanico = mapearDtoAEntidad(dto);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(mecanicoService.guardar(mecanico));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Cambiar la disponibilidad de un mecánico existente.
    @Operation(summary = "Cambiar disponibilidad")
    @PatchMapping("/{id}/disponibilidad")
    public ResponseEntity<Object> cambiarDisponibilidad(
            @PathVariable String id,
            @RequestParam boolean disponible) {
        try {
            return ResponseEntity.ok(mecanicoService.cambiarDisponibilidad(id, disponible));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Actualizar los datos de un mecánico identificado por su ID.
    @Operation(summary = "Actualizar mecánico")
    @PutMapping("/{id}")
    public ResponseEntity<Object> actualizar(@PathVariable String id,
                                             @Valid @RequestBody MecanicoRequestDTO dto) {
        try {
            Mecanico mecanico = mapearDtoAEntidad(dto);

            return ResponseEntity.ok(mecanicoService.actualizar(id, mecanico));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Eliminar un mecánico por su ID.
    @Operation(summary = "Eliminar por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminar(@PathVariable String id) {
        try {
            mecanicoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Método auxiliar para convertir el DTO recibido en la entidad Mecanico.
    private Mecanico mapearDtoAEntidad(MecanicoRequestDTO dto) {
        Mecanico mecanico = new Mecanico();
        mecanico.setNombre(dto.getNombre());
        mecanico.setEspecialidad(dto.getEspecialidad());
        mecanico.setEstaDisponible(dto.isEstaDisponible());
        return mecanico;
    }
}