package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.EstadisticaPartido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EstadisticaPartidoRepository extends JpaRepository<EstadisticaPartido, Long> {
    List<EstadisticaPartido> findByPartidoId(Long partidoId);
    List<EstadisticaPartido> findByJugadoraId(Long jugadoraId);
    List<EstadisticaPartido> findByJugadoraEntrenadorId(Long entrenadorId);
}
