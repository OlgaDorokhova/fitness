package org.example.fitness.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.example.fitness.mapper.WorkoutDtoMapper;
import org.example.fitness.model.dto.WorkoutDto;
import org.example.fitness.service.WorkoutService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/workout")
@RequiredArgsConstructor
public class WorkoutController {
    private final WorkoutService workoutService;
    private final WorkoutDtoMapper workoutDtoMapper;

    @GetMapping("/{id}")
    @Operation(summary = "Получение тренировки.",
            description = "Получение тренировки по id.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully updated"),
            @ApiResponse(responseCode = "404", description = "Workout not found."),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public WorkoutDto getWorkout(@PathVariable Long id) {
        return workoutDtoMapper.map(workoutService.findById(id));
    }

    @GetMapping("/")
    @Operation(summary = "Получение всех тренировок.",
            description = "Получение всех тренировок.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public List<WorkoutDto> getWorkouts() {
        return workoutDtoMapper.map(workoutService.findAll());
    }

    @PostMapping("/")
    @Operation(summary = "Создание новой тренировки.",
            description = "Создание новой тренировки.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully created"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public WorkoutDto createWorkout(@RequestBody WorkoutDto workoutDto) {
        return workoutDtoMapper.map(workoutService.save(workoutDtoMapper.map(workoutDto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удаление тренировки.",
            description = "Удаление тренировки по id.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Workout not found."),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public void deleteWorkout(@PathVariable Long id) {
        workoutService.deleteById(id);
    }

    @GetMapping("/title/{title}")
    @Operation(summary = "Получение тренировки по названию.",
            description = "Получение тренировки по названию.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Workout not found."),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public WorkoutDto getWorkoutByTitle(@PathVariable String title) {
        return workoutDtoMapper.map(workoutService.findByTitle(title));
    }

    @GetMapping("/difficulty/{difficulty}")
    @Operation(summary = "Получение тренировки по уровню сложности.",
            description = "Получение тренировки по уровню сложности.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Workout not found."),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public List<WorkoutDto> getWorkoutByDifficulty(@PathVariable int difficulty) {
        return workoutDtoMapper.map(workoutService.findByDifficulty(difficulty));
    }

    @PutMapping("/")
    @Operation(summary = "Обновление параметров тренировки.",
            description = "Обновление параметров тренировки - название, упражнения.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully updated"),
            @ApiResponse(responseCode = "404", description = "Workout not found."),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public WorkoutDto updateWorkout(@RequestBody WorkoutDto workoutDto) {
        return workoutDtoMapper.map(workoutService.update(workoutDtoMapper.map(workoutDto)));
    }
}
