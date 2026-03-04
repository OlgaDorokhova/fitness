package org.example.fitness.service;

import org.example.fitness.model.Client;

import java.util.List;

public interface ClientService {
    Client findById(Long id);
    List<Client> findAll();
    void deleteById(Long id);
    Client save(Client client);
    Client update(Client client);
    List<Client> findByActivity(boolean isActive);
    /**
     * Получить клиента из кэша (без обращения к БД)
     * @param id ID клиента
     * @return клиент из кэша или null если не найден
     */
    Client getFromCache(Long id);
    /**
     * Прогреть кэш (загрузить часто используемые данные)
     */
    void warmUpCache();
}
