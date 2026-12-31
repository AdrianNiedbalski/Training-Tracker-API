package com.example.Training.Tracker.exercise.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ExerciseResponseDTO {
    private final int id;
    private final String name;
    private final String category;
}
