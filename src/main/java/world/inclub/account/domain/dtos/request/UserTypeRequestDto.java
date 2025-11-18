package world.inclub.account.domain.dtos.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserTypeRequestDto {
    private Long usertypeId;
    private Long userclientid;
    private String tipo;
}

