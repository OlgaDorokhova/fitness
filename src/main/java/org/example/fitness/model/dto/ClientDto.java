package org.example.fitness.model.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class ClientDto {
    private Long id;
    private String name;
    private int difficulty;
    private LocalDate membershipStartDay;
    private ClientLoyaltyDto loyalty;
    private boolean isActive;
    private List<String> exercises;
}
