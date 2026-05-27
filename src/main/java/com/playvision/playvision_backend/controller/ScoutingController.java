package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.Scouting;
import com.playvision.playvision_backend.service.ScoutingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores/{entrenadorId}/scouting")
public class ScoutingController {

    private final ScoutingService scoutingService;

    public ScoutingController(ScoutingService scoutingService) {
        this.scoutingService = scoutingService;
    }

    @GetMapping
    public ResponseEntity<List<Scouting>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(scoutingService.getAll(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Scouting> getById(@PathVariable Long id) {
        return ResponseEntity.ok(scoutingService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Scouting> create(@PathVariable Long entrenadorId,
                                           @RequestBody Scouting scouting) {
        return ResponseEntity.ok(scoutingService.save(scouting, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Scouting> update(@PathVariable Long id,
                                           @RequestBody Scouting scouting) {
        return ResponseEntity.ok(scoutingService.update(id, scouting));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        scoutingService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
