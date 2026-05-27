package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
    Optional<Entrenador> findByEmail(String email);
    boolean existsByEmail(String email);
}
