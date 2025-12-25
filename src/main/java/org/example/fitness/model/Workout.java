package org.example.fitness.model;

import lombok.Data;

import java.util.List;

@Data
public class Workout {
    private Long id;
    private String title;
    private int difficulty;
    private List<String> exercises;
}
