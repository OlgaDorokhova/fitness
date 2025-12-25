package org.example.fitness.mapper;

import org.example.fitness.config.MapStructConfig;
import org.example.fitness.model.Workout;
import org.example.fitness.model.entity.WorkoutEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(config = MapStructConfig.class)
public interface WorkoutEntityMapper {
    Workout map(WorkoutEntity workoutEntity);
    WorkoutEntity map(Workout workout);
    List<Workout> map(List<WorkoutEntity> workoutEntities);
}
