package org.example.fitness.mapper;

import org.example.fitness.config.MapStructConfig;
import org.example.fitness.model.Workout;
import org.example.fitness.model.dto.WorkoutDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(config = MapStructConfig.class)
public interface WorkoutDtoMapper {
    WorkoutDto map(Workout workout);
    List<WorkoutDto> map(List<Workout> workouts);
    Workout map(WorkoutDto workoutDto);
}
