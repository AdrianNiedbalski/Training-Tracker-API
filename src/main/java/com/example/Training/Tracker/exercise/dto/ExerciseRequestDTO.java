package com.example.Training.Tracker.exercise.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExerciseRequestDTO {
    @NotBlank(message = "Exercise name is required.")
    @Size(max = 100, message = "Exercise name must not exceed 100 characters.")
    private String name;
    @NotBlank(message = "Exercise category is required.")
    @Size(max = 50, message = "Exercise category must not exceed 50 characters.")
    private String category;
}
