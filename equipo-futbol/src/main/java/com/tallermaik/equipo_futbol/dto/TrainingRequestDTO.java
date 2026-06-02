package com.tallermaik.equipo_futbol.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

public class TrainingRequestDTO {

    @NotNull
    private LocalDate weekStart;

    @NotNull
    @Min(1)
    @Max(3)
    private Integer sessionNumber;

    @NotEmpty
    @Valid
    private List<PlayerTrainingScoreDTO> results;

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

    public List<PlayerTrainingScoreDTO> getResults() {
        return results;
    }

    public void setResults(List<PlayerTrainingScoreDTO> results) {
        this.results = results;
    }
}
