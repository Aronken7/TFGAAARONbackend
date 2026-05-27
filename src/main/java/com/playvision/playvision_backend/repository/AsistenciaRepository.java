package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {
    List<Asistencia> findByEntrenadorId(Long entrenadorId);
    List<Asistencia> findByEntrenadorIdAndTipoAndReferenciaId(Long entrenadorId, String tipo, Long referenciaId);
}
