package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PartidoRepository extends JpaRepository<Partido, Long> {
    List<Partido> findByEntrenadorIdOrderByFechaDesc(Long entrenadorId);
}
