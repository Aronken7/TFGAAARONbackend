package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.EventoPartido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventoPartidoRepository extends JpaRepository<EventoPartido, Long> {
    List<EventoPartido> findByEntrenadorId(Long entrenadorId);
    List<EventoPartido> findByEntrenadorIdAndPartidoId(Long entrenadorId, Long partidoId);
}
