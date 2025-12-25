package org.example.fitness.mapper;

import org.example.fitness.config.MapStructConfig;
import org.example.fitness.model.ClientLoyalty;
import org.example.fitness.model.dto.ClientLoyaltyDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(config = MapStructConfig.class)
public interface ClientLoyaltyDtoMapper {
    ClientLoyaltyDto map(ClientLoyalty clientLoyalty);
    ClientLoyalty map(ClientLoyaltyDto clientLoyaltyDto);
    List<ClientLoyaltyDto> map(List<ClientLoyalty> clientLoyalties);
}
