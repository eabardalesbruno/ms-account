package world.inclub.account.domain.dtos.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GenderRequestDto {
    private Long genderid;
    private String genderdesc;
}

