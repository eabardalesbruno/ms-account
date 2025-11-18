package world.inclub.account.domain.dtos.account;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class UserClientDto {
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdat;
    private Long walletid;
    private Boolean isuserinclub;
    private Integer rewardpoints;
}
