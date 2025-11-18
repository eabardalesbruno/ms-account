package world.inclub.account.domain.dtos.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GenderResponseDto {
    private Long genderid;
    private String genderdesc;
}

