package world.inclub.account.domain.dtos.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserclientResponseDto {
    private Long userclientid;
    private Integer registertypeid;
    private Integer userlevelid;
    private Integer idcountry;
    private Integer genderid;
    private String codeuser;
    private String firstname;
    private String lastname;
    private Integer documenttypeid;
    private String documentnumber;
    private String birthdate;
    private String role;
    private String civilstatus;
    private String city;
    private String address;
    private String cellnumber;
    private String email;
    private String password;
    private Boolean googleauth;
    private String googleid;
    private String googleemail;
    private String username;
    private String status;
    private String createdat;
    private Long walletid;
    private Boolean isuserinclub;
    private Integer rewardpoints;
}
