package com.example.Training.Tracker.exercise;

import com.example.Training.Tracker.exercise.dto.ExercisePatchDTO;
import com.example.Training.Tracker.exercise.dto.ExerciseRequestDTO;
import com.example.Training.Tracker.exercise.dto.ExerciseResponseDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exercises")
public class ExerciseController {
    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @GetMapping
    public Collection<ExerciseResponseDTO> getAllExercises() {
        return exerciseService.getAllExercises();
    }

    @GetMapping("/{id}")
    public ExerciseResponseDTO getExerciseById(@PathVariable Integer id) {
        return exerciseService.getExerciseById(id);
    }

    @PostMapping
    public void addExercise(@Valid @RequestBody ExerciseRequestDTO exerciseDTO) {
        exerciseService.addExercise(exerciseDTO);
    }

    @PutMapping("/{id}")
    public ExerciseResponseDTO updateExercise(@Valid @PathVariable Integer id, @RequestBody ExerciseRequestDTO exerciseDTO) {
        return exerciseService.updateExercise(id, exerciseDTO);
    }

    @PatchMapping("/{id}")
    public ExerciseResponseDTO patchExcercise(@Valid @PathVariable Integer id, @RequestBody ExercisePatchDTO exerciseDTO) {
        return exerciseService.patchExercise(id, exerciseDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteExercise(@PathVariable Integer id) {
        exerciseService.deleteExercise(id);
    }
}