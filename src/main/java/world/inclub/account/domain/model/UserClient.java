package world.inclub.account.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class
UserClient {
    private Long userclientid;
    private Long registertypeid;
    private Long userlevelid;
    private Long idcountry;
    private Long genderid;
    private String codeuser;
    private String firstname;
    private String lastname;
    private Long documenttypeid;
    private String documentnumber;
    private LocalDate birthdate;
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
    private LocalDateTime createdat;
    private Long walletid;
    private Boolean isuserinclub;
    private Integer rewardpoints;
}
