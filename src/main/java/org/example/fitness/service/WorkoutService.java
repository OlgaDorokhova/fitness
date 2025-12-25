package org.example.fitness.service;

import org.example.fitness.model.Workout;
import org.example.fitness.model.dto.WorkoutDto;

import java.util.List;

public interface WorkoutService {
    Workout findById(Long id);
    Workout save(Workout workout);
    Workout update(Workout workout);
    List<Workout> findAll();
    void deleteById(Long id);
    List<Workout> findByDifficulty(int difficulty);
    Workout findByTitle(String title);
}
