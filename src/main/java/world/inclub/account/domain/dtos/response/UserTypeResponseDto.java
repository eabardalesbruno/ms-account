package world.inclub.account.domain.dtos.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserTypeResponseDto {
    private Long usertypeId;
    private Long userclientid;
    private String tipo;
}

