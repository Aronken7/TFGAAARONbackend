package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Jugadora;
import com.playvision.playvision_backend.service.JugadoraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/jugadoras")
public class JugadoraController {

    private final JugadoraService jugadoraService;

    public JugadoraController(JugadoraService jugadoraService) {
        this.jugadoraService = jugadoraService;
    }

    @GetMapping
    public ResponseEntity<List<Jugadora>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(jugadoraService.getAll(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jugadora> getById(@PathVariable Long id) {
        return ResponseEntity.ok(jugadoraService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Jugadora> create(@PathVariable Long entrenadorId,
                                           @RequestBody Jugadora jugadora) {
        return ResponseEntity.ok(jugadoraService.save(jugadora, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Jugadora> update(@PathVariable Long id,
                                           @RequestBody Jugadora jugadora) {
        return ResponseEntity.ok(jugadoraService.update(id, jugadora));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jugadoraService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
