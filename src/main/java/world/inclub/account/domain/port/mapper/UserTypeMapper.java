package world.inclub.account.domain.port.mapper;

import world.inclub.account.domain.dtos.request.UserTypeRequestDto;
import world.inclub.account.domain.dtos.response.UserTypeResponseDto;
import world.inclub.account.domain.entities.UserType;

public interface UserTypeMapper {
    UserType toEntity(UserTypeRequestDto dto);
    UserTypeResponseDto toResponseDto(UserType entity);
}

