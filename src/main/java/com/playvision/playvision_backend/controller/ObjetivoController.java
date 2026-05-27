package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Objetivo;
import com.playvision.playvision_backend.service.ObjetivoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/objetivos")
public class ObjetivoController {

    private final ObjetivoService objetivoService;

    public ObjetivoController(ObjetivoService objetivoService) {
        this.objetivoService = objetivoService;
    }

    @GetMapping
    public ResponseEntity<List<Objetivo>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(objetivoService.getByEntrenador(entrenadorId));
    }

    @PostMapping
    public ResponseEntity<Objetivo> create(@PathVariable Long entrenadorId,
                                           @RequestBody Objetivo objetivo) {
        return ResponseEntity.ok(objetivoService.save(objetivo, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Objetivo> update(@PathVariable Long id,
                                           @RequestBody Objetivo datos) {
        return ResponseEntity.ok(objetivoService.update(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        objetivoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
