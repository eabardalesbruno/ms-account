package world.inclub.account.domain.port.mapper;

import world.inclub.account.domain.dtos.request.GenderRequestDto;
import world.inclub.account.domain.dtos.response.GenderResponseDto;
import world.inclub.account.domain.entities.Gender;

public interface GenderMapper {
    Gender toEntity(GenderRequestDto dto);
    GenderResponseDto toResponseDto(Gender entity);
}

