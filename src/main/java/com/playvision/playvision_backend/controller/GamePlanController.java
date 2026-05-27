package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.GamePlan;
import com.playvision.playvision_backend.service.GamePlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/game-plan")
public class GamePlanController {

    private final GamePlanService gamePlanService;

    public GamePlanController(GamePlanService gamePlanService) {
        this.gamePlanService = gamePlanService;
    }

    @GetMapping
    public ResponseEntity<List<GamePlan>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(gamePlanService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GamePlan> getById(@PathVariable Long id) {
        return ResponseEntity.ok(gamePlanService.getById(id));
    }

    @PostMapping
    public ResponseEntity<GamePlan> create(@PathVariable Long entrenadorId,
                                           @RequestBody GamePlan gamePlan) {
        return ResponseEntity.ok(gamePlanService.save(gamePlan, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GamePlan> update(@PathVariable Long id,
                                           @RequestBody GamePlan gamePlan) {
        return ResponseEntity.ok(gamePlanService.update(id, gamePlan));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gamePlanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
