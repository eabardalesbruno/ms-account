package world.inclub.account.domain.port.mapper;

import world.inclub.account.domain.dtos.request.CountryRequestDto;
import world.inclub.account.domain.dtos.response.CountryResponseDto;
import world.inclub.account.domain.entities.Country;

public interface CountryMapper {
    Country toEntity(CountryRequestDto dto);
    CountryResponseDto toResponseDto(Country entity);
}
