package com.example.Training.Tracker.exercise;

import com.example.Training.Tracker.exercise.dto.ExercisePatchDTO;
import com.example.Training.Tracker.exercise.dto.ExerciseRequestDTO;
import com.example.Training.Tracker.exercise.dto.ExerciseResponseDTO;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class ExerciseService {
    private final ExerciseJpaRepository exerciseJpaRepository;
    private final ExerciseMapper exerciseMapper;

    public ExerciseService(ExerciseJpaRepository exerciseJpaRepository, ExerciseMapper exerciseMapper) {
        this.exerciseJpaRepository = exerciseJpaRepository;
        this.exerciseMapper = exerciseMapper;
    }

    public Collection<ExerciseResponseDTO> getAllExercises() {
        List<ExerciseEntity> exerciseEntitiesList = exerciseJpaRepository.findAll();
        List<ExerciseResponseDTO> exerciseDTOList = new ArrayList<>();

        for (ExerciseEntity exerciseEntity : exerciseEntitiesList) {
            exerciseDTOList.add(exerciseMapper.toResponseDTO(exerciseEntity));
        }
        return exerciseDTOList;
    }

    public ExerciseResponseDTO getExerciseById(Integer id) {
        return exerciseMapper.toResponseDTO(findExerciseOrThrow(id));
    }

    public void addExercise(ExerciseRequestDTO exerciseDTO) {
        exerciseJpaRepository.save(exerciseMapper.toEntity(exerciseDTO));
    }

    @Transactional
    public ExerciseResponseDTO updateExercise(Integer id, ExerciseRequestDTO exerciseDTO) {
        ExerciseEntity exerciseEntity = findExerciseOrThrow(id);
        exerciseEntity.setName(exerciseDTO.getName());
        exerciseEntity.setCategory(exerciseDTO.getCategory());
        return exerciseMapper.toResponseDTO(exerciseEntity);
    }

    @Transactional
    public ExerciseResponseDTO patchExercise(Integer id, ExercisePatchDTO exerciseDTO) {
        ExerciseEntity exerciseEntity = findExerciseOrThrow(id);

        if (exerciseDTO.getName() != null) {
            exerciseEntity.setName(exerciseDTO.getName());
        }
        if (exerciseDTO.getCategory() != null) {
            exerciseEntity.setCategory(exerciseDTO.getCategory());
        }

        return exerciseMapper.toResponseDTO(exerciseEntity);
    }

    @Transactional
    public void deleteExercise(Integer id) {
        exerciseJpaRepository.delete(findExerciseOrThrow(id));
    }

    private ExerciseEntity findExerciseOrThrow(Integer id) {
        return exerciseJpaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Exercise with " + id + " not found."
                ));
    }
}
