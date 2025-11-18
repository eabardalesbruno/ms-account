package world.inclub.account.domain.port.mapper;

import world.inclub.account.domain.dtos.account.UserClientDto;
import world.inclub.account.domain.dtos.request.CountryRequestDto;
import world.inclub.account.domain.dtos.response.CountryResponseDto;
import world.inclub.account.domain.entities.Country;
import world.inclub.account.domain.entities.UserClient;

public interface AccountMapper {
    UserClientDto toDto(UserClient entity);

    UserClient toEntity(UserClientDto dto);

    CountryResponseDto toCountryResponseDto(Country country);

    Country toCountryEntity(CountryRequestDto dto);
}
