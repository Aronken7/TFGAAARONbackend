package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.PizarraJugada;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PizarraJugadaRepository extends JpaRepository<PizarraJugada, Long> {
    List<PizarraJugada> findByEntrenadorIdOrderByFechaCreacionDesc(Long entrenadorId);
}
