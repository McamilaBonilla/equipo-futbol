package com.tallermaik.equipo_futbol.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScoreCalculatorTest {

    @Test
    void calculateSessionScore_appliesWeights() {
        double score = ScoreCalculator.calculateSessionScore(80, 70, 90);
        assertEquals(82.0, score, 0.001);
    }

    @Test
    void calculateWeeklyAverage_returnsMeanOfThreeSessions() {
        double average = ScoreCalculator.calculateWeeklyAverage(80.0, 70.0, 90.0);
        assertEquals(80.0, average, 0.001);
    }
}
