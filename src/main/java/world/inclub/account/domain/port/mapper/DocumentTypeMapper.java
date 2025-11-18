package world.inclub.account.domain.port.mapper;

import world.inclub.account.domain.dtos.request.DocumentTypeRequestDto;
import world.inclub.account.domain.dtos.response.DocumentTypeResponseDto;
import world.inclub.account.domain.entities.DocumentType;

public interface DocumentTypeMapper {
    DocumentType toEntity(DocumentTypeRequestDto dto);
    DocumentTypeResponseDto toResponseDto(DocumentType entity);
}

