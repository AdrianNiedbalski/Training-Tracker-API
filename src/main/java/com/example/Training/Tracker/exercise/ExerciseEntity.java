package com.example.Training.Tracker.exercise;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ExerciseEntity {
    @Id
    @GeneratedValue
    private int id;
    @Column(nullable = false, length = 100)
    private String name;
    @Column(nullable = false, length = 50)
    private String category;

    public ExerciseEntity() {
    }

    public ExerciseEntity(String name, String category) {
        this.name = name;
        this.category = category;
    }
}