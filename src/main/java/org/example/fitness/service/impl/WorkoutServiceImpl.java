package org.example.fitness.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.fitness.exception.WorkoutNotFoundException;
import org.example.fitness.mapper.WorkoutEntityMapper;
import org.example.fitness.model.Workout;
import org.example.fitness.model.entity.WorkoutEntity;
import org.example.fitness.repository.WorkoutRepository;
import org.example.fitness.service.WorkoutService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutServiceImpl implements WorkoutService {
    private final WorkoutRepository repository;
    private final WorkoutEntityMapper mapper;
    private final WorkoutRepository workoutRepository;

    @Override
    @Transactional(readOnly = true)
    public Workout findById(Long id) {
        WorkoutEntity workoutEntity = repository.findById(id)
                .orElseThrow(() -> new WorkoutNotFoundException("Workout not found"));
        return mapper.map(workoutEntity);
    }

    @Override
    @Transactional
    public Workout save(Workout workout) {
        WorkoutEntity workoutEntity = mapper.map(workout);
        WorkoutEntity savedEntity = repository.save(workoutEntity);
        return mapper.map(savedEntity);
    }

    @Override
    @Transactional
    public Workout update(Workout workout) {
        WorkoutEntity workoutEntity = repository.findById(workout.getId())
                .orElseThrow(() -> new WorkoutNotFoundException("Workout not found"));
        workoutEntity.setDifficulty(workout.getDifficulty());
        workoutEntity.setTitle(workout.getTitle());
        workoutEntity.setExercises(workout.getExercises());
        WorkoutEntity updatedWorkout = repository.save(workoutEntity);
        return mapper.map(updatedWorkout);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Workout> findAll() {
        List<WorkoutEntity> workoutEntities = repository.findAll();
        return mapper.map(workoutEntities);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        WorkoutEntity workoutEntity = workoutRepository.findById(id)
                        .orElseThrow(() -> new WorkoutNotFoundException("Workout not found"));
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Workout> findByDifficulty(int difficulty) {
        List<WorkoutEntity> workoutEntities = repository.findByDifficulty(difficulty);
        return mapper.map(workoutEntities);
    }

    @Override
    @Transactional(readOnly = true)
    public Workout findByTitle(String title) {
        WorkoutEntity workoutEntity = repository.findByTitle(title);
        return mapper.map(workoutEntity);
    }
}
