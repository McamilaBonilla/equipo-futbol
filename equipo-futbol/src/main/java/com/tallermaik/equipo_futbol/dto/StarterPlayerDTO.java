package com.tallermaik.equipo_futbol.dto;

public class StarterPlayerDTO {

    private Long playerId;
    private String name;
    private Double finalScore;

    public StarterPlayerDTO() {
    }

    public StarterPlayerDTO(Long playerId, String name, Double finalScore) {
        this.playerId = playerId;
        this.name = name;
        this.finalScore = finalScore;
    }

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getFinalScore() {
        return finalScore;
    }

    public void setFinalScore(Double finalScore) {
        this.finalScore = finalScore;
    }
}
