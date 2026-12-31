package com.example.Training.Tracker.exercise;

import org.springframework.stereotype.Component;

@Component
public class ExerciseMapper {
    ExerciseJpaRepository exerciseJpaRepository;

    public ExerciseDTO toDTO(ExerciseEntity entity) {

        return new ExerciseDTO(
                entity.getId(),
                entity.getName(),
                entity.getCategory()
        );
    }

    public ExerciseEntity toEntity (ExerciseDTO dto) {
        return new ExerciseEntity(
                dto.getName(),
                dto.getCategory()
        );
    }
}
