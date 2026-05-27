package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.PizarraJugada;
import com.playvision.playvision_backend.service.PizarraJugadaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/pizarra")
public class PizarraJugadaController {

    private final PizarraJugadaService pizarraJugadaService;

    public PizarraJugadaController(PizarraJugadaService pizarraJugadaService) {
        this.pizarraJugadaService = pizarraJugadaService;
    }

    @GetMapping
    public ResponseEntity<List<PizarraJugada>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(pizarraJugadaService.getAll(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PizarraJugada> getById(@PathVariable Long id) {
        return ResponseEntity.ok(pizarraJugadaService.getById(id));
    }

    @PostMapping
    public ResponseEntity<PizarraJugada> create(@PathVariable Long entrenadorId,
                                                @RequestBody PizarraJugada jugada) {
        return ResponseEntity.ok(pizarraJugadaService.save(jugada, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PizarraJugada> update(@PathVariable Long id,
                                                @RequestBody PizarraJugada jugada) {
        return ResponseEntity.ok(pizarraJugadaService.update(id, jugada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        pizarraJugadaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
