package com.tallermaik.equipo_futbol.repository;

import com.tallermaik.equipo_futbol.entity.TrainingResultEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainingResultRepository extends JpaRepository<TrainingResultEntity, Long> {

    List<TrainingResultEntity> findByTrainingSessionId(Long trainingSessionId);
}
