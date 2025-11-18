package world.inclub.account.domain.dtos.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DocumentTypeRequestDto {
    private Long id;
    private String name;
    private Long idcountry;
}

