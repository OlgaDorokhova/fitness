package org.example.fitness.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.fitness.exception.ClientNotFoundException;
import org.example.fitness.mapper.ClientEntityMapper;
import org.example.fitness.model.Client;
import org.example.fitness.model.entity.ClientEntity;
import org.example.fitness.model.entity.ClientLoyaltyEntity;
import org.example.fitness.repository.ClientLoyaltyRepository;
import org.example.fitness.repository.ClientRepository;
import org.example.fitness.service.ClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;
    private final ClientLoyaltyRepository clientLoyaltyRepository;
    private final ClientEntityMapper clientEntityMapper;

    @Override
    @Transactional(readOnly = true)
    public Client findById(Long id) {
        ClientEntity clientEntity = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException("Client not found"));
        return clientEntityMapper.map(clientEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Client> findAll() {
        List<ClientEntity> clientEntities = clientRepository.findAll();
        return clientEntityMapper.map(clientEntities);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        ClientEntity clientEntity = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException("Client not found"));
        clientRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Client save(Client client) {
        ClientLoyaltyEntity clientLoyaltyEntity = new ClientLoyaltyEntity();
        ClientEntity clientEntity = clientEntityMapper.map(client);
        clientEntity.setActive(true);
        clientEntity.setDifficulty(1);
        clientEntity.setMembershipStartDay(LocalDate.now());

        clientLoyaltyEntity.setDiscount(0);
        clientLoyaltyEntity.setLastUpdated(LocalDate.now());
        clientLoyaltyEntity.setMonthsActive(0);
        clientEntity.setLoyalty(clientLoyaltyEntity);
        ClientEntity savedClient = clientRepository.save(clientEntity);
        return clientEntityMapper.map(savedClient);
    }

    //Предлагал еще целиком маппить, не по полям - ClientEntity entity = mapper.toEntity(client);
    @Override
    @Transactional
    public Client update(Client client) {
        ClientEntity existingClient = clientRepository.findById(client.getId()).orElseThrow(() -> new RuntimeException("Client not found with id: " + client.getId()));
        existingClient.setName(client.getName());
        existingClient.setDifficulty(client.getDifficulty());
        if (client.getExercises() != null) {
            existingClient.setExercises(client.getExercises());
        } else {
            existingClient.setExercises(List.of());
        }
        ClientEntity updatedClient = clientRepository.save(existingClient);
        return clientEntityMapper.map(updatedClient);
    }

    @Override
    public List<Client> findByActivity(boolean isActive) {
        List<ClientEntity> clientEntities = clientRepository.findAllByActive(isActive);
        return clientEntityMapper.map(clientEntities);
    }
}
