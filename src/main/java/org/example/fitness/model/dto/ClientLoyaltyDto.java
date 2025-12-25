package org.example.fitness.model.dto;

import lombok.Data;
import org.example.fitness.model.Client;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ClientLoyaltyDto {
    private Long id;
    private int monthsActive;
    private int discount;
    private LocalDate lastUpdated;
}
