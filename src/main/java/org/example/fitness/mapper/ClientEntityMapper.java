package org.example.fitness.mapper;

import org.example.fitness.config.MapStructConfig;
import org.example.fitness.model.Client;
import org.example.fitness.model.entity.ClientEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(config = MapStructConfig.class,uses = ClientLoyaltyEntityMapper.class)
public interface ClientEntityMapper {
    Client map(ClientEntity clientEntity);
    ClientEntity map(Client client);
    List<Client> map(List<ClientEntity> clientEntities);
}
