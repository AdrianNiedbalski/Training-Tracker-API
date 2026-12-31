package com.example.Training.Tracker.exercise;

import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exercises")
public class ExerciseController {
    private ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @GetMapping
    public Collection<ExerciseDTO> getAllExercises() {
        return exerciseService.getAllExercises();
    }

    @GetMapping("/{id}")
    public ExerciseDTO getExerciseById(@PathVariable Integer id) {
        return exerciseService.getExerciseById(id);
    }

    @PostMapping
    public void addExercise(@RequestBody ExerciseDTO exerciseDTO) {
        exerciseService.addExercise(exerciseDTO);
    }

    @PutMapping("/{id}")
    public ExerciseDTO updateExercise(@PathVariable Integer id, @RequestBody ExerciseDTO exerciseDTO) {
        return exerciseService.updateExercise(id, exerciseDTO);
    }

    @PatchMapping("/{id}")
    public ExerciseDTO patchExcercise(@PathVariable Integer id, @RequestBody ExerciseDTO exerciseDTO) {
        return exerciseService.patchExercise(id, exerciseDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteExercise(@PathVariable Integer id) {
        exerciseService.deleteExercise(id);
    }
}