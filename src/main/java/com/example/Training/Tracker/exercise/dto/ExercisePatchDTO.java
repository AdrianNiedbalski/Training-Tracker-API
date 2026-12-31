package com.example.Training.Tracker.exercise.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExercisePatchDTO {
    @Size(max = 100, message = "Exercise name must not exceed 100 characters.")
    @Pattern(regexp = "(?sU).*\\S.*", message = "Exercise name must not be blank")
    private String name;
    @Size(max = 50, message = "Exercise category must not exceed 50 characters.")
    @Pattern(regexp = "(?sU).*\\S.*", message = "Exercise category must not be blank")    private String category;
}
