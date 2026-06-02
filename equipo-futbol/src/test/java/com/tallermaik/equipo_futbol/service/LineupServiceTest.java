package com.tallermaik.equipo_futbol.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.tallermaik.equipo_futbol.entity.PlayerEntity;
import com.tallermaik.equipo_futbol.entity.TrainingResultEntity;
import com.tallermaik.equipo_futbol.entity.TrainingSessionEntity;
import com.tallermaik.equipo_futbol.exception.InsufficientDataException;
import com.tallermaik.equipo_futbol.repository.PlayerRepository;
import com.tallermaik.equipo_futbol.repository.TrainingResultRepository;
import com.tallermaik.equipo_futbol.repository.TrainingSessionRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LineupServiceTest {

    @Mock
    private TrainingSessionRepository trainingSessionRepository;

    @Mock
    private TrainingResultRepository trainingResultRepository;

    @Mock
    private PlayerRepository playerRepository;

    @InjectMocks
    private LineupService lineupService;

    @Test
    void getStartingLineup_throwsWhenLessThanThreeTrainings() {
        LocalDate week = LocalDate.of(2026, 6, 2);
        when(trainingSessionRepository.countByWeekStart(week)).thenReturn(2L);

        InsufficientDataException ex = assertThrows(
                InsufficientDataException.class,
                () -> lineupService.getStartingLineup(week));

        assertEquals(InsufficientDataException.DEFAULT_MESSAGE, ex.getMessage());
    }

    @Test
    void getStartingLineup_returnsBestPlayerFirst() {
        LocalDate week = LocalDate.of(2026, 6, 2);
        List<PlayerEntity> players = buildPlayers(7);

        TrainingSessionEntity s1 = session(week, 1, 10L);
        TrainingSessionEntity s2 = session(week, 2, 11L);
        TrainingSessionEntity s3 = session(week, 3, 12L);

        when(trainingSessionRepository.countByWeekStart(week)).thenReturn(3L);
        when(trainingSessionRepository.findByWeekStartOrderBySessionNumberAsc(week))
                .thenReturn(List.of(s1, s2, s3));
        when(playerRepository.findAll()).thenReturn(players);

        when(trainingResultRepository.findByTrainingSessionId(10L))
                .thenReturn(buildResults(s1, players, 100, 0));
        when(trainingResultRepository.findByTrainingSessionId(11L))
                .thenReturn(buildResults(s2, players, 100, 0));
        when(trainingResultRepository.findByTrainingSessionId(12L))
                .thenReturn(buildResults(s3, players, 100, 0));

        var response = lineupService.getStartingLineup(week);

        assertEquals(1L, response.getStarters().get(0).getPlayerId());
        assertEquals(100.0, response.getStarters().get(0).getFinalScore());
        assertEquals(5, response.getStarters().size());
    }

    private static List<PlayerEntity> buildPlayers(int count) {
        List<PlayerEntity> players = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            PlayerEntity player = new PlayerEntity("Jugador " + i, i);
            player.setId((long) i);
            players.add(player);
        }
        return players;
    }

    private static TrainingSessionEntity session(LocalDate week, int number, long id) {
        TrainingSessionEntity session = new TrainingSessionEntity(week, number);
        session.setId(id);
        return session;
    }

    private static List<TrainingResultEntity> buildResults(
            TrainingSessionEntity session,
            List<PlayerEntity> players,
            double leaderScore,
            double othersScore) {
        List<TrainingResultEntity> results = new ArrayList<>();
        for (PlayerEntity player : players) {
            double score = player.getId() == 1L ? leaderScore : othersScore;
            results.add(result(session, player, score, score, score));
        }
        return results;
    }

    private static TrainingResultEntity result(
            TrainingSessionEntity session,
            PlayerEntity player,
            double shot,
            double speed,
            double passes) {
        TrainingResultEntity entity = new TrainingResultEntity();
        entity.setTrainingSession(session);
        entity.setPlayer(player);
        entity.setShotPower(shot);
        entity.setSpeed(speed);
        entity.setEffectivePasses(passes);
        return entity;
    }
}
