package org.example.fitness.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.fitness.model.Client;
import org.example.fitness.model.Workout;
import org.example.fitness.service.ClientService;
import org.example.fitness.service.RecommendationService;
import org.example.fitness.service.WorkoutService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class RecommendationServiceImpl implements RecommendationService {
    private final ClientService clientService;
    private final WorkoutService workoutService;

    @Override
    @Transactional
    public Client getClientAfterRecommendation(Long id) {
        Client client = clientService.findById(id);
        int clientLevel = client.getDifficulty();
        List<Workout> workouts = workoutService.findByDifficulty(clientLevel);
        List<String> list = workouts.stream()
                .flatMap(workout -> workout.getExercises() != null ? workout.getExercises().stream() : Stream.empty())
                .toList();
        client.setExercises(list);
        return clientService.update(client);
    }
}

//Варианты проверок
//List<String> list = workouts.stream()
//        .map(Workout::getExercises)  // Получаем List<String> или null
//        .filter(Objects::nonNull)    // Отфильтровываем null
//        .flatMap(List::stream)       // "Разворачиваем" оставшиеся списки
//        .toList();

//List<String> list = workouts.stream()
//        .flatMap(workout ->
//                Optional.ofNullable(workout.getExercises())
//                        .map(List::stream)
//                        .orElseGet(Stream::empty)
//        )
//        .toList();

//Если нужно также отфильтровать null внутри списка упражнений:
//List<String> list = workouts.stream()
//        .map(Workout::getExercises)
//        .filter(Objects::nonNull)
//        .flatMap(List::stream)
//        .filter(Objects::nonNull)  // Дополнительная фильтрация null в элементах
//        .toList();
