package org.example.fitness;

import org.example.fitness.model.Client;
import org.example.fitness.model.Workout;
import org.example.fitness.service.ClientService;
import org.example.fitness.service.impl.RecommendationServiceImpl;
import org.example.fitness.service.WorkoutService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RecommendationServiceImplTest {

    @Mock
    private ClientService clientService;
    @Mock
    private WorkoutService workoutService;
    @InjectMocks
    private RecommendationServiceImpl recommendationService;

    private static final Long WORKOUT_ID = 1L;
    private static final Long RECOMMENDATION_ID = 1L;
    private static final int DIFFICULTY = 2;

    @Test
    @DisplayName("Client after recommendation correct")
    void getClientAfterRecommendation_CorrectExercises() {
        Long client_id = 1L;
        Client mockClient = new Client();
        mockClient.setId(client_id);
        mockClient.setDifficulty(DIFFICULTY);

        Workout workout = new Workout();
        workout.setExercises(List.of("Press", "Pull-ups"));

        Workout workoutWithoutExercises = new Workout();

        when(clientService.findById(client_id)).thenReturn(mockClient);
        when(workoutService.findByDifficulty(DIFFICULTY)).thenReturn(List.of(workout, workoutWithoutExercises));
        when(clientService.update(mockClient)).thenReturn(mockClient);

        Client result = recommendationService.getClientAfterRecommendation(client_id);

        assertNotNull(result);
        assertEquals(List.of("Press", "Pull-ups"), result.getExercises());

        verify(clientService, times(1)).findById(client_id);
        verify(workoutService, times(1)).findByDifficulty(DIFFICULTY);
        verify(clientService, times(1)).update(mockClient);
    }

    @Test
    @DisplayName("Get client with empty exercises")
    void getClientWithEmptyExercises_CorrectExercises() {
        Long client_id = 2L;
        Client mockClient = new Client();
        mockClient.setId(client_id);
        mockClient.setDifficulty(DIFFICULTY);

        when(clientService.findById(client_id)).thenReturn(mockClient);
        when(workoutService.findByDifficulty(DIFFICULTY)).thenReturn(List.of());
        when(clientService.update(mockClient)).thenReturn(mockClient);

        Client result = recommendationService.getClientAfterRecommendation(client_id);

        verify(clientService, times(1)).update(mockClient);
        assertTrue(result.getExercises().isEmpty());
    }
}
