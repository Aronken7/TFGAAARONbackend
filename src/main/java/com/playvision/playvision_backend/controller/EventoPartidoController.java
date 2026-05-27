package com.playvision.playvision_backend.controller;

import com.playvision.playvision_backend.entity.EventoPartido;
import com.playvision.playvision_backend.service.EventoPartidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/entrenadores/{entrenadorId}/eventos-partido")
public class EventoPartidoController {

    private final EventoPartidoService eventoPartidoService;

    public EventoPartidoController(EventoPartidoService eventoPartidoService) {
        this.eventoPartidoService = eventoPartidoService;
    }

    @GetMapping
    public ResponseEntity<List<EventoPartido>> getAll(@PathVariable Long entrenadorId) {
        return ResponseEntity.ok(eventoPartidoService.getByEntrenador(entrenadorId));
    }

    @GetMapping("/partidos/{partidoId}")
    public ResponseEntity<List<EventoPartido>> getByPartido(@PathVariable Long entrenadorId,
                                                            @PathVariable Long partidoId) {
        return ResponseEntity.ok(eventoPartidoService.getByPartido(entrenadorId, partidoId));
    }

    @PostMapping
    public ResponseEntity<EventoPartido> create(@PathVariable Long entrenadorId,
                                                @RequestBody EventoPartido eventoPartido) {
        return ResponseEntity.ok(eventoPartidoService.save(eventoPartido, entrenadorId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        eventoPartidoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
