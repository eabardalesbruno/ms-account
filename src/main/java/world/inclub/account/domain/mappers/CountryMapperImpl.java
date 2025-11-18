package world.inclub.account.domain.mappers;

import org.springframework.stereotype.Component;
import world.inclub.account.domain.dtos.request.CountryRequestDto;
import world.inclub.account.domain.dtos.response.CountryResponseDto;
import world.inclub.account.domain.entities.Country;
import world.inclub.account.domain.port.mapper.CountryMapper;

@Component
public class CountryMapperImpl implements CountryMapper {
    @Override
    public Country toEntity(CountryRequestDto dto) {
        if (dto == null) return null;
        return Country.builder()
            .id(dto.getIdCountry())
            .iso(dto.getIso())
            .name(dto.getName())
            .niceName(dto.getNicename())
            .iso3(dto.getIso3())
            .numCode(dto.getNumcode())
            .phoneCode(dto.getPhonecode())
            .symbol(dto.getSymbol())
            .courtesy(dto.getCourtesy())
            .build();
    }
    @Override
    public CountryResponseDto toResponseDto(Country entity) {
        if (entity == null) return null;
        return CountryResponseDto.builder()
            .idcountry(entity.getId())
            .iso(entity.getIso())
            .name(entity.getName())
            .nicename(entity.getNiceName())
            .iso3(entity.getIso3())
            .numcode(entity.getNumCode())
            .phonecode(entity.getPhoneCode())
            .symbol(entity.getSymbol())
            .courtesy(entity.getCourtesy())
            .build();
    }
}
