package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.WellnessDiario;
import com.playvision.playvision_backend.service.WellnessDiarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/wellness")
public class WellnessDiarioController {

    private final WellnessDiarioService wellnessDiarioService;

    public WellnessDiarioController(WellnessDiarioService wellnessDiarioService) {
        this.wellnessDiarioService = wellnessDiarioService;
    }

    @GetMapping
    public ResponseEntity<List<WellnessDiario>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(wellnessDiarioService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<List<WellnessDiario>> getByJugadora(@PathVariable Long entrenadorId,
                                                              @PathVariable Long jugadoraId) {
        return ResponseEntity.ok(wellnessDiarioService.getByJugadora(entrenadorId, jugadoraId));
    }

    @PostMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<WellnessDiario> create(@PathVariable Long entrenadorId,
                                                 @PathVariable Long jugadoraId,
                                                 @RequestBody WellnessDiario wellness) {
        return ResponseEntity.ok(wellnessDiarioService.save(wellness, entrenadorId, jugadoraId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WellnessDiario> update(@PathVariable Long id,
                                                 @RequestBody WellnessDiario datos) {
        return ResponseEntity.ok(wellnessDiarioService.update(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        wellnessDiarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
