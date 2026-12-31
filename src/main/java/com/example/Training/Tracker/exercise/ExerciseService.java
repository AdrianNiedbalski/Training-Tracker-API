package com.example.Training.Tracker.exercise;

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

    public Collection<ExerciseDTO> getAllExercises() {
        List<ExerciseEntity> exerciseEntitiesList = exerciseJpaRepository.findAll();
        List<ExerciseDTO> exerciseDTOList = new ArrayList<>();

        for (ExerciseEntity exerciseEntity : exerciseEntitiesList) {
            exerciseDTOList.add(exerciseMapper.toDTO(exerciseEntity));
        }
        return exerciseDTOList;
    }

    public ExerciseDTO getExerciseById(Integer id) {
        return exerciseMapper.toDTO(findExerciseOrThrow(id));
    }

    public void addExercise(ExerciseDTO exerciseDTO) {
        exerciseJpaRepository.save(exerciseMapper.toEntity(exerciseDTO));
    }

    @Transactional
    public ExerciseDTO updateExercise(Integer id, ExerciseDTO exerciseDTO) {
        ExerciseEntity exerciseEntity = findExerciseOrThrow(id);
        exerciseEntity.setName(exerciseDTO.getName());
        exerciseEntity.setCategory(exerciseDTO.getCategory());
        return exerciseMapper.toDTO(exerciseEntity);
    }

    @Transactional
    public ExerciseDTO patchExercise(Integer id, ExerciseDTO exerciseDTO) {
        ExerciseEntity exerciseEntity = findExerciseOrThrow(id);

        if (exerciseDTO.getName() != null) {
            exerciseEntity.setName(exerciseDTO.getName());
        }
        if (exerciseDTO.getCategory() != null) {
            exerciseEntity.setCategory(exerciseDTO.getCategory());
        }

        return exerciseMapper.toDTO(exerciseEntity);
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
