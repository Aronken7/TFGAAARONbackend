package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.AsignacionSesion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AsignacionSesionRepository extends JpaRepository<AsignacionSesion, Long> {
    List<AsignacionSesion> findBySesionId(Long sesionId);
    void deleteBySesionId(Long sesionId);
}
