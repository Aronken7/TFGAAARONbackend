package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Convocatoria;
import com.playvision.playvision_backend.service.ConvocatoriaRemoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/convocatorias")
public class ConvocatoriaRemoteController {

    private final ConvocatoriaRemoteService convocatoriaRemoteService;

    public ConvocatoriaRemoteController(ConvocatoriaRemoteService convocatoriaRemoteService) {
        this.convocatoriaRemoteService = convocatoriaRemoteService;
    }

    @GetMapping("/partidos/{partidoId}")
    public ResponseEntity<List<Convocatoria>> getByPartido(@PathVariable Long entrenadorId,
                                                           @PathVariable Long partidoId) {
        return ResponseEntity.ok(convocatoriaRemoteService.getByPartido(entrenadorId, partidoId));
    }

    @PostMapping("/partidos/{partidoId}")
    public ResponseEntity<List<Convocatoria>> saveAll(@PathVariable Long entrenadorId,
                                                      @PathVariable Long partidoId,
                                                      @RequestBody List<Convocatoria> lista) {
        return ResponseEntity.ok(convocatoriaRemoteService.saveAll(lista, entrenadorId, partidoId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        convocatoriaRemoteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
