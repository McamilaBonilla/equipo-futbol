package com.tallermaik.equipo_futbol.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Notas de UN jugador en UN entrenamiento.
 */
@Entity
@Table(name = "training_results")
public class TrainingResultEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @ManyToOne = muchos resultados pertenecen a un mismo entrenamiento.
     * FetchType.LAZY = no carga todo hasta que lo necesites (buena práctica JPA).
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "training_session_id", nullable = false)
    private TrainingSessionEntity trainingSession;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id", nullable = false)
    private PlayerEntity player;

    /** Potencia de tiro (0-100 o la escala que use tu enunciado). */
    @Column(name = "shot_power", nullable = false)
    private Double shotPower;

    @Column(nullable = false)
    private Double speed;

    @Column(name = "effective_passes", nullable = false)
    private Double effectivePasses;

    public TrainingResultEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TrainingSessionEntity getTrainingSession() {
        return trainingSession;
    }

    public void setTrainingSession(TrainingSessionEntity trainingSession) {
        this.trainingSession = trainingSession;
    }

    public PlayerEntity getPlayer() {
        return player;
    }

    public void setPlayer(PlayerEntity player) {
        this.player = player;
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