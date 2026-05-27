package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Ejercicio;
import com.playvision.playvision_backend.service.EjercicioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/ejercicios")
public class EjercicioController {

    private final EjercicioService ejercicioService;

    public EjercicioController(EjercicioService ejercicioService) {
        this.ejercicioService = ejercicioService;
    }

    @GetMapping
    public ResponseEntity<List<Ejercicio>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(ejercicioService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ejercicio> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ejercicioService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Ejercicio> create(@PathVariable Long entrenadorId,
                                            @RequestBody Ejercicio ejercicio) {
        return ResponseEntity.ok(ejercicioService.save(ejercicio, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ejercicio> update(@PathVariable Long id,
                                            @RequestBody Ejercicio ejercicio) {
        return ResponseEntity.ok(ejercicioService.update(id, ejercicio));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ejercicioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
