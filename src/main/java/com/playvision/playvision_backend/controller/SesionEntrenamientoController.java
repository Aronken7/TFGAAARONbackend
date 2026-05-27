package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.SesionEntrenamiento;
import com.playvision.playvision_backend.service.SesionEntrenamientoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/sesiones")
public class SesionEntrenamientoController {

    private final SesionEntrenamientoService sesionService;

    public SesionEntrenamientoController(SesionEntrenamientoService sesionService) {
        this.sesionService = sesionService;
    }

    @GetMapping
    public ResponseEntity<List<SesionEntrenamiento>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(sesionService.getAll(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SesionEntrenamiento> getById(@PathVariable Long id) {
        return ResponseEntity.ok(sesionService.getById(id));
    }

    @PostMapping
    public ResponseEntity<SesionEntrenamiento> create(@PathVariable Long entrenadorId,
                                                      @RequestBody SesionEntrenamiento sesion) {
        return ResponseEntity.ok(sesionService.save(sesion, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SesionEntrenamiento> update(@PathVariable Long id,
                                                      @RequestBody SesionEntrenamiento sesion) {
        return ResponseEntity.ok(sesionService.update(id, sesion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sesionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
