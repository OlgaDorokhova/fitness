package org.example.fitness.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "loyalty")
public class ClientLoyaltyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "client_loyalty_seq")
    @SequenceGenerator(name = "client_loyalty_seq", sequenceName = "client_loyalty_seq", allocationSize = 1)
    private Long id;
    private int monthsActive;
    private int discount;
    private LocalDate lastUpdated;
}
