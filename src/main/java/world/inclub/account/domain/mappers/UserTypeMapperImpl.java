package world.inclub.account.domain.mappers;

import org.springframework.stereotype.Component;
import world.inclub.account.domain.dtos.request.UserTypeRequestDto;
import world.inclub.account.domain.dtos.response.UserTypeResponseDto;
import world.inclub.account.domain.entities.UserType;
import world.inclub.account.domain.port.mapper.UserTypeMapper;

@Component
public class UserTypeMapperImpl implements UserTypeMapper {
    @Override
    public UserType toEntity(UserTypeRequestDto dto) {
        if (dto == null) return null;
        UserType entity = new UserType();
        entity.setTypeId(dto.getUsertypeId());
        entity.setUserClientId(dto.getUserclientid());
        entity.setTypeName(dto.getTipo());
        return entity;
    }
    @Override
    public UserTypeResponseDto toResponseDto(UserType entity) {
        if (entity == null) return null;
        return UserTypeResponseDto.builder()
            .usertypeId(entity.getTypeId())
            .userclientid(entity.getUserClientId())
            .tipo(entity.getTypeName())
            .build();
    }
}
