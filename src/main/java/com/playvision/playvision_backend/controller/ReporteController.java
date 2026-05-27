package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Reporte;
import com.playvision.playvision_backend.service.ReporteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping
    public ResponseEntity<List<Reporte>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(reporteService.getAll(entrenadorId));
    }

    @PostMapping
    public ResponseEntity<Reporte> create(@PathVariable Long entrenadorId,
                                          @RequestBody Reporte reporte) {
        return ResponseEntity.ok(reporteService.save(reporte, entrenadorId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reporteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
