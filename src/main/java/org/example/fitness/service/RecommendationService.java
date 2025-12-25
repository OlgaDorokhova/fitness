package org.example.fitness.service;

import org.example.fitness.model.Client;

public interface RecommendationService {
    Client getClientAfterRecommendation(Long id);
}
