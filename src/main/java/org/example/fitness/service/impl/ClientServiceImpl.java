package org.example.fitness.service.impl;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.fitness.exception.ClientNotFoundException;
import org.example.fitness.mapper.ClientEntityMapper;
import org.example.fitness.model.Client;
import org.example.fitness.model.entity.ClientEntity;
import org.example.fitness.model.entity.ClientLoyaltyEntity;
import org.example.fitness.repository.ClientLoyaltyRepository;
import org.example.fitness.repository.ClientRepository;
import org.example.fitness.service.ClientService;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "clients") // Общая конфигурация кэша
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;
    private final ClientLoyaltyRepository clientLoyaltyRepository;
    private final ClientEntityMapper clientEntityMapper;
    private final RedisTemplate<String, Client> redisTemplate;

    @Override
    @Transactional(readOnly = true)
    @Cacheable(key = "#id", unless = "#result == null")
    public Client findById(Long id) {
        // Сначала пробуем получить из кэша
        Client cachedClient = getFromCache(id);
        if (cachedClient != null) {
            return cachedClient;
        }
        ClientEntity clientEntity = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException("Client not found"));
        Client client = clientEntityMapper.map(clientEntity);
        // Сохраняем в кэш
        cacheClient(client);
        return client;
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(key = "'all'", unless = "#result.isEmpty()")
    public List<Client> findAll() {
        List<ClientEntity> clientEntities = clientRepository.findAll();
        // Кэшируем каждого клиента отдельно
        List<Client> clients = clientEntityMapper.map(clientEntities);
        clients.forEach(this::cacheClient);
        return clients;
    }

    @Override
    @Transactional
    @CacheEvict(key = "#id")
    public void deleteById(Long id) {
        ClientEntity clientEntity = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException("Client not found"));
        clientRepository.deleteById(id);
    }

    @Override
    @Transactional
    @CachePut(key = "#result.id")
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
    @CachePut(key = "#client.id")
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
    @Transactional(readOnly = true)
    @Cacheable(key = "'active:' + #isActive", unless = "#result.isEmpty()")
    public List<Client> findByActivity(boolean isActive) {
        List<ClientEntity> clientEntities = clientRepository.findAllByActive(isActive);
        return clientEntityMapper.map(clientEntities);
    }

    @Override
    public Client getFromCache(Long id) {
        return null;
    }

    private void cacheClient(Client client) {
        String key = "client:" + client.getId();
        redisTemplate.opsForValue().set(key, client, Duration.ofHours(1));
    }

    // Метод для массовой загрузки в кэш
    @PostConstruct
    public void warmUpCache() {
        List<ClientEntity> activeClients = clientRepository.findAllByActive(true);
        List<Client> clients = clientEntityMapper.map(activeClients);

        // Кэшируем активных клиентов
        clients.forEach(client -> {
            redisTemplate.opsForValue().set(
                    "client:" + client.getId(),
                    client,
                    Duration.ofMinutes(30)
            );
        });

        // Кэшируем список активных клиентов
        redisTemplate.opsForValue().set(
                "clients::active:true",
                (Client) clients,
                Duration.ofMinutes(15)
        );
    }
}
