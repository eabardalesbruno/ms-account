package world.inclub.account.domain.mappers;

import org.springframework.stereotype.Component;
import world.inclub.account.domain.dtos.request.DocumentTypeRequestDto;
import world.inclub.account.domain.dtos.response.DocumentTypeResponseDto;
import world.inclub.account.domain.entities.DocumentType;
import world.inclub.account.domain.port.mapper.DocumentTypeMapper;

@Component
public class DocumentTypeMapperImpl implements DocumentTypeMapper {
    @Override
    public DocumentType toEntity(DocumentTypeRequestDto dto) {
        if (dto == null) return null;
        DocumentType entity = new DocumentType();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setIdcountry(dto.getIdcountry());
        return entity;
    }
    @Override
    public DocumentTypeResponseDto toResponseDto(DocumentType entity) {
        if (entity == null) return null;
        return DocumentTypeResponseDto.builder()
            .id(entity.getId())
            .name(entity.getName())
            .idcountry(entity.getIdcountry())
            .build();
    }
}
