package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Asistencia;
import com.playvision.playvision_backend.service.AsistenciaRemoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/asistencias")
public class AsistenciaRemoteController {

    private final AsistenciaRemoteService asistenciaRemoteService;

    public AsistenciaRemoteController(AsistenciaRemoteService asistenciaRemoteService) {
        this.asistenciaRemoteService = asistenciaRemoteService;
    }

    @GetMapping
    public ResponseEntity<List<Asistencia>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(asistenciaRemoteService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/referencia/{tipo}/{referenciaId}")
    public ResponseEntity<List<Asistencia>> getByReferencia(@PathVariable Long entrenadorId,
                                                            @PathVariable String tipo,
                                                            @PathVariable Long referenciaId) {
        return ResponseEntity.ok(asistenciaRemoteService.getByReferencia(entrenadorId, tipo, referenciaId));
    }

    @PostMapping
    public ResponseEntity<Asistencia> create(@PathVariable Long entrenadorId,
                                             @RequestBody Asistencia asistencia) {
        return ResponseEntity.ok(asistenciaRemoteService.save(asistencia, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Asistencia> update(@PathVariable Long id,
                                             @RequestBody Asistencia asistencia) {
        return ResponseEntity.ok(asistenciaRemoteService.update(id, asistencia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        asistenciaRemoteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
