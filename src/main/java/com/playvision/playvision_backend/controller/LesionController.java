package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Lesion;
import com.playvision.playvision_backend.service.LesionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/lesiones")
public class LesionController {

    private final LesionService lesionService;

    public LesionController(LesionService lesionService) {
        this.lesionService = lesionService;
    }

    @GetMapping
    public ResponseEntity<List<Lesion>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(lesionService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<List<Lesion>> getByJugadora(@PathVariable Long entrenadorId,
                                                      @PathVariable Long jugadoraId) {
        return ResponseEntity.ok(lesionService.getByJugadora(entrenadorId, jugadoraId));
    }

    @PostMapping
    public ResponseEntity<Lesion> create(@PathVariable Long entrenadorId,
                                         @RequestBody Lesion lesion) {
        return ResponseEntity.ok(lesionService.save(lesion, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Lesion> update(@PathVariable Long id,
                                         @RequestBody Lesion datos) {
        return ResponseEntity.ok(lesionService.update(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        lesionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
