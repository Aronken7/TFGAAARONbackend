package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.EstadisticaPartido;
import com.playvision.playvision_backend.service.EstadisticaPartidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/estadisticas-partido")
public class EstadisticaPartidoController {

    private final EstadisticaPartidoService estadisticaPartidoService;

    public EstadisticaPartidoController(EstadisticaPartidoService estadisticaPartidoService) {
        this.estadisticaPartidoService = estadisticaPartidoService;
    }

    @GetMapping
    public ResponseEntity<List<EstadisticaPartido>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(estadisticaPartidoService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/partidos/{partidoId}")
    public ResponseEntity<List<EstadisticaPartido>> getByPartido(@PathVariable Long partidoId) {
        return ResponseEntity.ok(estadisticaPartidoService.getByPartido(partidoId));
    }

    @PostMapping("/jugadoras/{jugadoraId}/partidos/{partidoId}")
    public ResponseEntity<EstadisticaPartido> create(@PathVariable Long jugadoraId,
                                                     @PathVariable Long partidoId,
                                                     @RequestBody EstadisticaPartido stats) {
        return ResponseEntity.ok(estadisticaPartidoService.save(stats, jugadoraId, partidoId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadisticaPartido> update(@PathVariable Long id,
                                                     @RequestBody EstadisticaPartido datos) {
        return ResponseEntity.ok(estadisticaPartidoService.update(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        estadisticaPartidoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
