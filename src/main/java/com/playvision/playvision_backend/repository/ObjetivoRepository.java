package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Objetivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ObjetivoRepository extends JpaRepository<Objetivo, Long> {
    List<Objetivo> findByEntrenadorId(Long entrenadorId);
}
