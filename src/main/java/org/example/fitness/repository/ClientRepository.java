package org.example.fitness.repository;

import org.example.fitness.model.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {
    @Query("SELECT c from ClientEntity c where c.isActive = :active")
    List<ClientEntity> findAllByActive(@Param("active") boolean active);
}
