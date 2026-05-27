package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Convocatoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

public interface ConvocatoriaRepository extends JpaRepository<Convocatoria, Long> {
    List<Convocatoria> findByEntrenadorId(Long entrenadorId);
    List<Convocatoria> findByEntrenadorIdAndPartidoId(Long entrenadorId, Long partidoId);

    @Transactional
    void deleteByEntrenadorIdAndPartidoId(Long entrenadorId, Long partidoId);
}
