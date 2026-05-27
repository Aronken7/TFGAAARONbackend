package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.RivalPerfil;
import com.playvision.playvision_backend.service.RivalPerfilService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/rival-perfil")
public class RivalPerfilController {

    private final RivalPerfilService rivalPerfilService;

    public RivalPerfilController(RivalPerfilService rivalPerfilService) {
        this.rivalPerfilService = rivalPerfilService;
    }

    @GetMapping
    public ResponseEntity<List<RivalPerfil>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(rivalPerfilService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RivalPerfil> getById(@PathVariable Long id) {
        return ResponseEntity.ok(rivalPerfilService.getById(id));
    }

    @PostMapping
    public ResponseEntity<RivalPerfil> create(@PathVariable Long entrenadorId,
                                              @RequestBody RivalPerfil rivalPerfil) {
        return ResponseEntity.ok(rivalPerfilService.save(rivalPerfil, entrenadorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RivalPerfil> update(@PathVariable Long id,
                                              @RequestBody RivalPerfil rivalPerfil) {
        return ResponseEntity.ok(rivalPerfilService.update(id, rivalPerfil));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        rivalPerfilService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
