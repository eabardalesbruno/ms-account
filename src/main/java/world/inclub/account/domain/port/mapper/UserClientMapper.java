package world.inclub.account.domain.port.mapper;

import world.inclub.account.domain.dtos.request.userclientRequestDto;
import world.inclub.account.domain.dtos.response.UserclientResponseDto;
import world.inclub.account.domain.entities.UserClient;

public interface UserClientMapper {
    UserClient toEntity(userclientRequestDto userclientRequestDto);
    UserclientResponseDto toResponseDto(UserClient userClient);
}

