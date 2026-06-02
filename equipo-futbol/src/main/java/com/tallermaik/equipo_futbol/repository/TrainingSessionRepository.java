package com.tallermaik.equipo_futbol.repository;

import com.tallermaik.equipo_futbol.entity.TrainingSessionEntity;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainingSessionRepository extends JpaRepository<TrainingSessionEntity, Long> {

    long countByWeekStart(LocalDate weekStart);

    boolean existsByWeekStartAndSessionNumber(LocalDate weekStart, Integer sessionNumber);

    List<TrainingSessionEntity> findByWeekStartOrderBySessionNumberAsc(LocalDate weekStart);
}
