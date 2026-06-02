package com.tallermaik.equipo_futbol.dto;

import java.time.LocalDate;
import java.util.List;

public class LineupResponseDTO {

    private LocalDate weekStart;
    private List<StarterPlayerDTO> starters;

    public LineupResponseDTO() {
    }

    public LineupResponseDTO(LocalDate weekStart, List<StarterPlayerDTO> starters) {
        this.weekStart = weekStart;
        this.starters = starters;
    }

    public LocalDate getWeekStart() {
        return weekStart;
    }

    public void setWeekStart(LocalDate weekStart) {
        this.weekStart = weekStart;
    }

    public List<StarterPlayerDTO> getStarters() {
        return starters;
    }

    public void setStarters(List<StarterPlayerDTO> starters) {
        this.starters = starters;
    }
}
