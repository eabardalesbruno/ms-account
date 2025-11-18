package world.inclub.account.domain.mappers;

import org.springframework.stereotype.Component;
import world.inclub.account.domain.dtos.request.GenderRequestDto;
import world.inclub.account.domain.dtos.response.GenderResponseDto;
import world.inclub.account.domain.entities.Gender;
import world.inclub.account.domain.port.mapper.GenderMapper;

@Component
public class GenderMapperImpl implements GenderMapper {
    @Override
    public Gender toEntity(GenderRequestDto dto) {
        if (dto == null) return null;
        return Gender.builder()
            .id(dto.getGenderid())
            .description(dto.getGenderdesc())
            .build();
    }
    @Override
    public GenderResponseDto toResponseDto(Gender entity) {
        if (entity == null) return null;
        return GenderResponseDto.builder()
            .genderid(entity.getId())
            .genderdesc(entity.getDescription())
            .build();
    }
}
