package org.example.fitness.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.example.fitness.mapper.ClientDtoMapper;
import org.example.fitness.model.dto.ClientDto;
import org.example.fitness.service.ClientService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;
    private final ClientDtoMapper clientDtoMapper;

    @GetMapping("/{id}")
    @Operation(summary = "Получение клиента.",
            description = "Получает клиента по id.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Client not found"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public ClientDto getClient(@PathVariable Long id) {
        return clientDtoMapper.map(clientService.findById(id));
    }

    @GetMapping("/")
    @Operation(summary = "Получение всех клиентов.",
            description = "Получаем всех клиентов в системе.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public List<ClientDto> getAllClients() {
        return clientDtoMapper.map(clientService.findAll());
    }

    @PostMapping("/")
    @Operation(summary = "Создание клиента",
            description = "Создает нового клиента в системе.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Client not found"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public ClientDto createClient(@RequestBody ClientDto clientDto) {
        return clientDtoMapper.map(clientService.save(clientDtoMapper.map(clientDto)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удаление клиента по id",
            description = "Удаляет клиента из системы.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Successfully deleted"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteById(id);
    }

    @PutMapping("/")
    @Operation(summary = "Изменение данных клиента",
            description = "Изменяет данные клиента, уровень тренировок.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Client not found"),
            @ApiResponse(responseCode = "500", description = "Server error")
    })
    public ClientDto updateClient(@RequestBody ClientDto clientDto) {
        return clientDtoMapper.map(clientService.update(clientDtoMapper.map(clientDto)));
    }
}
