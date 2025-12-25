package org.example.fitness.repository;

import org.example.fitness.model.Workout;
import org.example.fitness.model.entity.WorkoutEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutRepository extends JpaRepository<WorkoutEntity, Long> {
    WorkoutEntity findByTitle(String title);
    List<WorkoutEntity> findByDifficulty(int difficulty);
}
