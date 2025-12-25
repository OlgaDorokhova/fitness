package org.example.fitness.mapper;

import org.example.fitness.config.MapStructConfig;
import org.example.fitness.model.Client;
import org.example.fitness.model.dto.ClientDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(config = MapStructConfig.class, uses = ClientLoyaltyDtoMapper.class)
public interface ClientDtoMapper {
    ClientDto map(Client client);
    List<ClientDto> map(List<Client> clients);
    Client map(ClientDto clientDto);
}
