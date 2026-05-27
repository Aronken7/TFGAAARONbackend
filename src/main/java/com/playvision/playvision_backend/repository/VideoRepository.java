package com.playvision.playvision_backend.repository;

import com.playvision.playvision_backend.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByEntrenadorId(Long entrenadorId);
}
