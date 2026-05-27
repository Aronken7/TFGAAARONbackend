package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Partido;
import com.playvision.playvision_backend.service.PartidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/partidos")
public class PartidoController {

    private final PartidoService partidoService;

    public PartidoController(PartidoService partidoService) {
        this.partidoService = partidoService;
    }

    @GetMapping
    public ResponseEntity<List<Partido>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(partidoService.getAll(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Partido> getById(@PathVariable Long id) {
        return ResponseEntity.ok(partidoService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Partido> create(@PathVariable Long entrenadorId,
                                          @RequestBody Partido partido) {
        return ResponseEntity.ok(partidoService.save(partido, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Partido> update(@PathVariable Long id,
                                          @RequestBody Partido partido) {
        return ResponseEntity.ok(partidoService.update(id, partido));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        partidoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
