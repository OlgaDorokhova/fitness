package org.example.fitness.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ClientLoyalty {
    private Long id;
    private int monthsActive;
    private int discount;
    private LocalDate lastUpdated;
}
