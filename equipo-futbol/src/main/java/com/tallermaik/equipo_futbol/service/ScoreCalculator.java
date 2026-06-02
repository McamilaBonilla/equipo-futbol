package com.tallermaik.equipo_futbol.service;

import com.tallermaik.equipo_futbol.config.AppConstants;

public final class ScoreCalculator {

    private ScoreCalculator() {
    }

    /**
     * Puntaje de una sesión: 20% tiro + 30% velocidad + 50% pases.
     */
    public static double calculateSessionScore(double shotPower, double speed, double effectivePasses) {
        return AppConstants.WEIGHT_SHOT_POWER * shotPower
                + AppConstants.WEIGHT_SPEED * speed
                + AppConstants.WEIGHT_EFFECTIVE_PASSES * effectivePasses;
    }

    /**
     * Promedio de los puntajes de sesión de la semana.
     */
    public static double calculateWeeklyAverage(double... sessionScores) {
        if (sessionScores.length == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (double score : sessionScores) {
            sum += score;
        }
        return sum / sessionScores.length;
    }
}
