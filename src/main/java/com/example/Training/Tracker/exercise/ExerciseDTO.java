package com.example.Training.Tracker.exercise;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExerciseDTO {
    private int id;
    private String name;
    private String category;

    public ExerciseDTO() {
    }

    public ExerciseDTO(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public ExerciseDTO(int id, String name, String category) {
        this.id = id;
        this.name = name;
        this.category = category;
    }
}