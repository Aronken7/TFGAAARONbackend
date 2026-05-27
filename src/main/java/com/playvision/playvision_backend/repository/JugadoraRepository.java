package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Jugadora;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JugadoraRepository extends JpaRepository<Jugadora, Long> {
    List<Jugadora> findByEntrenadorId(Long entrenadorId);
}
