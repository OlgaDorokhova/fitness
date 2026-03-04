package org.example.fitness.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.fitness.mapper.ClientEntityMapper;
import org.example.fitness.model.Client;
import org.example.fitness.model.entity.ClientEntity;
import org.example.fitness.repository.ClientRepository;
import org.example.fitness.service.ClientServiceCache;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientCacheServiceImpl implements ClientServiceCache {
    private final ClientRepository clientRepository;
    private final ClientEntityMapper clientEntityMapper;
    RedisTemplate<String, Client> redisTemplate = new RedisTemplate<>();
    // Методы для мониторинга кэша
    @Override
    public Map<String, Object> getCacheStats() {
        Map<String, Object> stats = new HashMap<>();

        // Количество ключей в кэше
        Set<String> keys = redisTemplate.keys("client:*");
        stats.put("cachedClientsCount", keys != null ? keys.size() : 0);

        // Количество активных клиентов в кэше
        Long activeClients = redisTemplate.opsForSet().size("active:clients");
        stats.put("cachedActiveClients", activeClients != null ? activeClients : 0);

        // Информация о TTL
        if (keys != null && !keys.isEmpty()) {
            List<Long> ttls = keys.stream()
                    .map(key -> redisTemplate.getExpire(key))
                    .filter(ttl -> ttl != null && ttl > 0)
                    .collect(Collectors.toList());

            if (!ttls.isEmpty()) {
                stats.put("avgTTL", ttls.stream().mapToLong(Long::longValue).average().orElse(0));
                stats.put("minTTL", ttls.stream().mapToLong(Long::longValue).min().orElse(0));
                stats.put("maxTTL", ttls.stream().mapToLong(Long::longValue).max().orElse(0));
            }
        }

        return stats;
    }

    // Очистка всего кэша
    @Override
    public void clearAllCache() {
        Set<String> keys = redisTemplate.keys("*");
        if (keys != null && !keys.isEmpty()) {
            redisTemplate.delete(keys);
        }
    }

    // Массовое обновление кэша
    @Override
    public void refreshAllActiveClientsCache() {
        List<ClientEntity> activeClients = clientRepository.findAllByActive(true);
        List<Client> clients = clientEntityMapper.map(activeClients);

        // Удаляем старый кэш
        redisTemplate.delete("clients::active:true");

        // Сохраняем новый
        if (!clients.isEmpty()) {
            redisTemplate.opsForValue().set(
                    "clients::active:true",
                    (Client) clients,
                    Duration.ofMinutes(15)
            );
        }
    }
}