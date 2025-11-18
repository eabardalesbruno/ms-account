package world.inclub.account.domain.dtos.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DocumentTypeResponseDto {
    private Long id;
    private String name;
    private Long idcountry;
}

