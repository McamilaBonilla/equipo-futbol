package com.tallermaik.equipo_futbol.service;

import com.tallermaik.equipo_futbol.config.AppConstants;
import com.tallermaik.equipo_futbol.dto.PlayerTrainingScoreDTO;
import com.tallermaik.equipo_futbol.dto.TrainingRequestDTO;
import com.tallermaik.equipo_futbol.dto.TrainingResponseDTO;
import com.tallermaik.equipo_futbol.entity.PlayerEntity;
import com.tallermaik.equipo_futbol.entity.TrainingResultEntity;
import com.tallermaik.equipo_futbol.entity.TrainingSessionEntity;
import com.tallermaik.equipo_futbol.exception.BadRequestException;
import com.tallermaik.equipo_futbol.repository.PlayerRepository;
import com.tallermaik.equipo_futbol.repository.TrainingResultRepository;
import com.tallermaik.equipo_futbol.repository.TrainingSessionRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TrainingService {

    private final TrainingSessionRepository trainingSessionRepository;
    private final TrainingResultRepository trainingResultRepository;
    private final PlayerRepository playerRepository;

    public TrainingService(
            TrainingSessionRepository trainingSessionRepository,
            TrainingResultRepository trainingResultRepository,
            PlayerRepository playerRepository) {
        this.trainingSessionRepository = trainingSessionRepository;
        this.trainingResultRepository = trainingResultRepository;
        this.playerRepository = playerRepository;
    }

    @Transactional
    public TrainingResponseDTO registerTraining(TrainingRequestDTO request) {
        validateTrainingRequest(request);

        if (trainingSessionRepository.existsByWeekStartAndSessionNumber(
                request.getWeekStart(), request.getSessionNumber())) {
            throw new BadRequestException(
                    "Ya existe el entrenamiento " + request.getSessionNumber()
                            + " para la semana " + request.getWeekStart());
        }

        if (trainingSessionRepository.countByWeekStart(request.getWeekStart())
                >= AppConstants.TRAININGS_PER_WEEK) {
            throw new BadRequestException("Ya se registraron los 3 entrenamientos de esta semana");
        }

        TrainingSessionEntity session = new TrainingSessionEntity(
                request.getWeekStart(), request.getSessionNumber());
        session = trainingSessionRepository.save(session);

        for (PlayerTrainingScoreDTO scoreDto : request.getResults()) {
            PlayerEntity player = playerRepository.findById(scoreDto.getPlayerId())
                    .orElseThrow(() -> new BadRequestException(
                            "Jugador no encontrado con id: " + scoreDto.getPlayerId()));

            TrainingResultEntity result = new TrainingResultEntity();
            result.setTrainingSession(session);
            result.setPlayer(player);
            result.setShotPower(scoreDto.getShotPower());
            result.setSpeed(scoreDto.getSpeed());
            result.setEffectivePasses(scoreDto.getEffectivePasses());
            trainingResultRepository.save(result);
        }

        return new TrainingResponseDTO(
                session.getId(),
                session.getWeekStart(),
                session.getSessionNumber(),
                "Entrenamiento registrado correctamente");
    }

    private void validateTrainingRequest(TrainingRequestDTO request) {
        List<PlayerTrainingScoreDTO> results = request.getResults();

        if (results.size() != AppConstants.SQUAD_SIZE) {
            throw new BadRequestException(
                    "Se requieren exactamente " + AppConstants.SQUAD_SIZE + " jugadores por entrenamiento");
        }

        long totalPlayers = playerRepository.count();
        if (totalPlayers != AppConstants.SQUAD_SIZE) {
            throw new BadRequestException(
                    "La plantilla debe tener " + AppConstants.SQUAD_SIZE + " jugadores registrados");
        }

        Set<Long> uniquePlayerIds = new HashSet<>();
        for (PlayerTrainingScoreDTO score : results) {
            if (!uniquePlayerIds.add(score.getPlayerId())) {
                throw new BadRequestException("Hay jugadores duplicados en el entrenamiento");
            }
        }
    }
}
