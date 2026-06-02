package com.tallermaik.equipo_futbol.service;

import com.tallermaik.equipo_futbol.config.AppConstants;
import com.tallermaik.equipo_futbol.dto.LineupResponseDTO;
import com.tallermaik.equipo_futbol.dto.StarterPlayerDTO;
import com.tallermaik.equipo_futbol.entity.PlayerEntity;
import com.tallermaik.equipo_futbol.entity.TrainingResultEntity;
import com.tallermaik.equipo_futbol.entity.TrainingSessionEntity;
import com.tallermaik.equipo_futbol.exception.InsufficientDataException;
import com.tallermaik.equipo_futbol.repository.PlayerRepository;
import com.tallermaik.equipo_futbol.repository.TrainingResultRepository;
import com.tallermaik.equipo_futbol.repository.TrainingSessionRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LineupService {

    private final TrainingSessionRepository trainingSessionRepository;
    private final TrainingResultRepository trainingResultRepository;
    private final PlayerRepository playerRepository;

    public LineupService(
            TrainingSessionRepository trainingSessionRepository,
            TrainingResultRepository trainingResultRepository,
            PlayerRepository playerRepository) {
        this.trainingSessionRepository = trainingSessionRepository;
        this.trainingResultRepository = trainingResultRepository;
        this.playerRepository = playerRepository;
    }

    @Transactional(readOnly = true)
    public LineupResponseDTO getStartingLineup(LocalDate weekStart) {
        long trainingCount = trainingSessionRepository.countByWeekStart(weekStart);
        if (trainingCount != AppConstants.TRAININGS_PER_WEEK) {
            throw new InsufficientDataException();
        }

        List<TrainingSessionEntity> sessions =
                trainingSessionRepository.findByWeekStartOrderBySessionNumberAsc(weekStart);

        if (sessions.size() != AppConstants.TRAININGS_PER_WEEK) {
            throw new InsufficientDataException();
        }

        Map<Long, List<Double>> sessionScoresByPlayer = new HashMap<>();
        Map<Long, String> playerNames = new HashMap<>();

        for (PlayerEntity player : playerRepository.findAll()) {
            playerNames.put(player.getId(), player.getName());
            sessionScoresByPlayer.put(player.getId(), new ArrayList<>());
        }

        for (TrainingSessionEntity session : sessions) {
            List<TrainingResultEntity> results =
                    trainingResultRepository.findByTrainingSessionId(session.getId());

            if (results.size() != AppConstants.SQUAD_SIZE) {
                throw new InsufficientDataException();
            }

            for (TrainingResultEntity result : results) {
                Long playerId = result.getPlayer().getId();
                double sessionScore = ScoreCalculator.calculateSessionScore(
                        result.getShotPower(), result.getSpeed(), result.getEffectivePasses());
                sessionScoresByPlayer.get(playerId).add(sessionScore);
            }
        }

        List<StarterPlayerDTO> rankedPlayers = new ArrayList<>();

        for (Map.Entry<Long, List<Double>> entry : sessionScoresByPlayer.entrySet()) {
            List<Double> scores = entry.getValue();
            if (scores.size() != AppConstants.TRAININGS_PER_WEEK) {
                throw new InsufficientDataException();
            }

            double[] scoreArray = scores.stream().mapToDouble(Double::doubleValue).toArray();
            double finalScore = ScoreCalculator.calculateWeeklyAverage(scoreArray);
            rankedPlayers.add(new StarterPlayerDTO(
                    entry.getKey(),
                    playerNames.get(entry.getKey()),
                    roundTwoDecimals(finalScore)));
        }

        rankedPlayers.sort(Comparator.comparing(StarterPlayerDTO::getFinalScore).reversed());

        List<StarterPlayerDTO> starters = rankedPlayers.stream()
                .limit(AppConstants.STARTING_LINEUP_SIZE)
                .toList();

        return new LineupResponseDTO(weekStart, starters);
    }

    private static double roundTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
