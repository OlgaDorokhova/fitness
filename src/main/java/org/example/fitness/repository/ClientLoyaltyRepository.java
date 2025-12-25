package org.example.fitness.repository;

import org.example.fitness.model.entity.ClientLoyaltyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientLoyaltyRepository extends JpaRepository<ClientLoyaltyEntity, Long> {


}
