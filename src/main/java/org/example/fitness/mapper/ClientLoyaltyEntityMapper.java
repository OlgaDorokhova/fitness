package org.example.fitness.mapper;

import org.example.fitness.config.MapStructConfig;
import org.example.fitness.model.ClientLoyalty;
import org.example.fitness.model.entity.ClientEntity;
import org.example.fitness.model.entity.ClientLoyaltyEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(config = MapStructConfig.class)
public interface ClientLoyaltyEntityMapper {
    ClientLoyalty map(ClientLoyaltyEntity clientLoyaltyEntity);
    ClientLoyaltyEntity map(ClientLoyalty clientLoyalty);
    List<ClientLoyalty> map(List<ClientLoyaltyEntity> clientEntities);
}
