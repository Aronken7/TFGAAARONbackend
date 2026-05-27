package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.HistorialFisico;
import com.playvision.playvision_backend.service.HistorialFisicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/historial-fisico")
public class HistorialFisicoController {

    private final HistorialFisicoService historialFisicoService;

    public HistorialFisicoController(HistorialFisicoService historialFisicoService) {
        this.historialFisicoService = historialFisicoService;
    }

    @GetMapping
    public ResponseEntity<List<HistorialFisico>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(historialFisicoService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<List<HistorialFisico>> getByJugadora(@PathVariable Long entrenadorId,
                                                               @PathVariable Long jugadoraId) {
        return ResponseEntity.ok(historialFisicoService.getByJugadora(entrenadorId, jugadoraId));
    }

    @PostMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<HistorialFisico> create(@PathVariable Long entrenadorId,
                                                  @PathVariable Long jugadoraId,
                                                  @RequestBody HistorialFisico historial) {
        return ResponseEntity.ok(historialFisicoService.save(historial, entrenadorId, jugadoraId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistorialFisico> update(@PathVariable Long id,
                                                  @RequestBody HistorialFisico datos) {
        return ResponseEntity.ok(historialFisicoService.update(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        historialFisicoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
