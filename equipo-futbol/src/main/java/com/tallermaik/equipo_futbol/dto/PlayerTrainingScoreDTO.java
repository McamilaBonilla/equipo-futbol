package com.tallermaik.equipo_futbol.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PlayerTrainingScoreDTO {

    @NotNull
    @Positive
    private Long playerId;

    @NotNull
    private Double shotPower;

    @NotNull
    private Double speed;

    @NotNull
    private Double effectivePasses;

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public Double getShotPower() {
        return shotPower;
    }

    public void setShotPower(Double shotPower) {
        this.shotPower = shotPower;
    }

    public Double getSpeed() {
        return speed;
    }

    public void setSpeed(Double speed) {
        this.speed = speed;
    }

    public Double getEffectivePasses() {
        return effectivePasses;
    }

    public void setEffectivePasses(Double effectivePasses) {
        this.effectivePasses = effectivePasses;
    }
}
