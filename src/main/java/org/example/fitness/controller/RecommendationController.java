package org.example.fitness.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.example.fitness.mapper.ClientDtoMapper;
import org.example.fitness.model.Client;
import org.example.fitness.model.dto.ClientDto;
import org.example.fitness.service.RecommendationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RecommendationController {
    private final RecommendationService recommendationService;
    private final ClientDtoMapper clientDtoMapper;

    @PostMapping("/recommendations")
    @Operation(summary = "Рекомендации клиенту",
            description = "При изменении уровня сложности рекомендует клиенту упражнения, соответствующие уровню.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Successfully updated"),
            @ApiResponse(responseCode = "404", description = "Client not found."),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public ClientDto updateWorkouts(@RequestBody ClientDto clientDto) {
        Client client = recommendationService.getClientAfterRecommendation(clientDto.getId());
        return clientDtoMapper.map(client);
    }
}
