package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.SkillRating;
import com.playvision.playvision_backend.service.SkillRatingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/skill-rating")
public class SkillRatingController {

    private final SkillRatingService skillRatingService;

    public SkillRatingController(SkillRatingService skillRatingService) {
        this.skillRatingService = skillRatingService;
    }

    @GetMapping
    public ResponseEntity<List<SkillRating>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(skillRatingService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<List<SkillRating>> getByJugadora(@PathVariable Long entrenadorId,
                                                           @PathVariable Long jugadoraId) {
        return ResponseEntity.ok(skillRatingService.getByJugadora(entrenadorId, jugadoraId));
    }

    @PostMapping("/jugadoras/{jugadoraId}")
    public ResponseEntity<SkillRating> create(@PathVariable Long entrenadorId,
                                              @PathVariable Long jugadoraId,
                                              @RequestBody SkillRating skillRating) {
        skillRating.setJugadoraId(jugadoraId);
        return ResponseEntity.ok(skillRatingService.save(skillRating, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SkillRating> update(@PathVariable Long id,
                                              @RequestBody SkillRating skillRating) {
        return ResponseEntity.ok(skillRatingService.update(id, skillRating));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        skillRatingService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
