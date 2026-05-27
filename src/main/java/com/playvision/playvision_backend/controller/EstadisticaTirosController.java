package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.EstadisticaTiros;
import com.playvision.playvision_backend.service.EstadisticaTirosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/estadisticas-tiros")
public class EstadisticaTirosController {

    private final EstadisticaTirosService estadisticaTirosService;

    public EstadisticaTirosController(EstadisticaTirosService estadisticaTirosService) {
        this.estadisticaTirosService = estadisticaTirosService;
    }

    @GetMapping
    public ResponseEntity<List<EstadisticaTiros>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(estadisticaTirosService.getByEntrenador(entrenadorId));
    }

    @PostMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<EstadisticaTiros> saveOrUpdate(@PathVariable Long jugadoraId,
                                                         @RequestBody EstadisticaTiros datos) {
        return ResponseEntity.ok(estadisticaTirosService.saveOrUpdate(jugadoraId, datos));
    }
}
