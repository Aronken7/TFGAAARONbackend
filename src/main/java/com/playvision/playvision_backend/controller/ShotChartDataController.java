package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.ShotChartData;
import com.playvision.playvision_backend.service.ShotChartDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/shot-chart")
public class ShotChartDataController {

    private final ShotChartDataService shotChartDataService;

    public ShotChartDataController(ShotChartDataService shotChartDataService) {
        this.shotChartDataService = shotChartDataService;
    }

    @GetMapping
    public ResponseEntity<List<ShotChartData>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(shotChartDataService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/partidos/{partidoId}")
    public ResponseEntity<List<ShotChartData>> getByPartido(@PathVariable Long entrenadorId,
                                                            @PathVariable Long partidoId) {
        return ResponseEntity.ok(shotChartDataService.getByPartido(entrenadorId, partidoId));
    }

    @GetMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<List<ShotChartData>> getByJugadora(@PathVariable Long entrenadorId,
                                                             @PathVariable Long jugadoraId) {
        return ResponseEntity.ok(shotChartDataService.getByJugadora(entrenadorId, jugadoraId));
    }

    @PostMapping
    public ResponseEntity<ShotChartData> create(@PathVariable Long entrenadorId,
                                                @RequestBody ShotChartData shotChartData) {
        return ResponseEntity.ok(shotChartDataService.save(shotChartData, entrenadorId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        shotChartDataService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/partidos/{partidoId}")
    public ResponseEntity<Void> deleteByPartido(@PathVariable Long entrenadorId,
                                                @PathVariable Long partidoId) {
        shotChartDataService.deleteByPartido(entrenadorId, partidoId);
        return ResponseEntity.noContent().build();
    }
}
