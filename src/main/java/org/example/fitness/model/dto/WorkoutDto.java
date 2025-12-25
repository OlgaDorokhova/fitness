package org.example.fitness.model.dto;

import lombok.Data;

import java.util.List;

@Data
public class WorkoutDto {
    private Long id;
    private String title;
    private int difficulty;
    private List<String> exercises;
}
