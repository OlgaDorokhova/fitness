package org.example.fitness.service;

import org.example.fitness.model.ClientLoyalty;
import org.example.fitness.service.impl.ClientLoyaltyServiceImpl;

public interface ClientLoyaltyService {
    ClientLoyalty refreshClientLoyalty(Long loyaltyId);
    void refreshClientLoyalties();
}
