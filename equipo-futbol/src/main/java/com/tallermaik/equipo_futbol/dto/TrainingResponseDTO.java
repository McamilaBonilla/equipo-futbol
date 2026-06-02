package com.tallermaik.equipo_futbol.dto;

import java.time.LocalDate;

public class TrainingResponseDTO {

    private Long trainingSessionId;
    private LocalDate weekStart;
    private Integer sessionNumber;
    private String message;

    public TrainingResponseDTO() {
    }

    public TrainingResponseDTO(Long trainingSessionId, LocalDate weekStart, Integer sessionNumber, String message) {
        this.trainingSessionId = trainingSessionId;
        this.weekStart = weekStart;
        this.sessionNumber = sessionNumber;
        this.message = message;
    }

    public Long getTrainingSessionId() {
        return trainingSessionId;
    }

    public void setTrainingSessionId(Long trainingSessionId) {
        this.trainingSessionId = trainingSessionId;
    }

    public LocalDate getWeekStart() {
        return weekStart;
    }

    public void setWeekStart(LocalDate weekStart) {
        this.weekStart = weekStart;
    }

    public Integer getSessionNumber() {
        return sessionNumber;
    }

    public void setSessionNumber(Integer sessionNumber) {
        this.sessionNumber = sessionNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
