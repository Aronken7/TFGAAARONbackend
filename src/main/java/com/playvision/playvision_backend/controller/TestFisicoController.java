package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.TestFisico;
import com.playvision.playvision_backend.service.TestFisicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/test-fisico")
public class TestFisicoController {

    private final TestFisicoService testFisicoService;

    public TestFisicoController(TestFisicoService testFisicoService) {
        this.testFisicoService = testFisicoService;
    }

    @GetMapping
    public ResponseEntity<List<TestFisico>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(testFisicoService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<List<TestFisico>> getByJugadora(@PathVariable Long entrenadorId,
                                                          @PathVariable Long jugadoraId) {
        return ResponseEntity.ok(testFisicoService.getByJugadora(entrenadorId, jugadoraId));
    }

    @PostMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<TestFisico> create(@PathVariable Long entrenadorId,
                                             @PathVariable Long jugadoraId,
                                             @RequestBody TestFisico test) {
        return ResponseEntity.ok(testFisicoService.save(test, entrenadorId, jugadoraId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TestFisico> update(@PathVariable Long id,
                                             @RequestBody TestFisico datos) {
        return ResponseEntity.ok(testFisicoService.update(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        testFisicoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
