package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.RivalPerfil;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RivalPerfilRepository extends JpaRepository<RivalPerfil, Long> {
    List<RivalPerfil> findByEntrenadorId(Long entrenadorId);
}
