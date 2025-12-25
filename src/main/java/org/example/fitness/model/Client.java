package org.example.fitness.model;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class Client {
    private Long id;
    private String name;
    private int difficulty;
    private boolean isActive;
    private LocalDate membershipStartDay;
    private ClientLoyalty loyalty;
    private List<String> exercises;
}
