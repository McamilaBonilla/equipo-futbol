package com.tallermaik.equipo_futbol.controller;

import com.tallermaik.equipo_futbol.dto.TrainingRequestDTO;
import com.tallermaik.equipo_futbol.dto.TrainingResponseDTO;
import com.tallermaik.equipo_futbol.service.TrainingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/trainings")
public class TrainingController {

    private final TrainingService trainingService;

    public TrainingController(TrainingService trainingService) {
        this.trainingService = trainingService;
    }

    @PostMapping
    public ResponseEntity<TrainingResponseDTO> registerTraining(
            @Valid @RequestBody TrainingRequestDTO request) {
        TrainingResponseDTO response = trainingService.registerTraining(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
