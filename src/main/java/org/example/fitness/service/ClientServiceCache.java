package org.example.fitness.service;

import java.util.Map;

public interface ClientServiceCache {

    /**
     * Очистить весь кэш клиентов
     */
    void clearAllCache();

    /**
     * Получить статистику кэша
     * @return Map со статистикой
     */
    Map<String, Object> getCacheStats();

    /**
     * Принудительно обновить кэш всех активных клиентов
     */
    void refreshAllActiveClientsCache();



}
