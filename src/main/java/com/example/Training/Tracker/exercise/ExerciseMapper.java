package com.example.Training.Tracker.exercise;

import com.example.Training.Tracker.exercise.dto.ExerciseRequestDTO;
import com.example.Training.Tracker.exercise.dto.ExerciseResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ExerciseMapper {

    public ExerciseResponseDTO toResponseDTO(ExerciseEntity entity) {
        return new ExerciseResponseDTO(
                entity.getId(),
                entity.getName(),
                entity.getCategory()
        );
    }

    public ExerciseEntity toEntity(ExerciseRequestDTO dto) {
        return new ExerciseEntity(
                dto.getName(),
                dto.getCategory()
        );
    }
}
