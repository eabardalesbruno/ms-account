package world.inclub.account.domain.dtos.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangePasswordRequest {
    private Long userId;
    private String email;
    private String currentPassword;
    private String newPassword;
}

