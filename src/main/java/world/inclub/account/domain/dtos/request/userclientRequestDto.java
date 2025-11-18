package world.inclub.account.domain.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class userclientRequestDto {


    private Long userclientid;

    @NotNull
    private Integer registertypeid;

    @NotNull
    private Integer userlevelid;

    @NotNull
    private Integer idcountry;

    @NotNull
    private Integer genderid;

    @NotBlank
    @Size(max = 50)
    private String codeuser;

    @NotBlank
    @Size(max = 100)
    private String firstname;

    @NotBlank
    @Size(max = 100)
    private String lastname;

    @NotNull
    private Integer documenttypeid;

    @NotBlank
    @Size(max = 30)
    private String documentnumber;

    @NotBlank
    private String birthdate;

    @NotBlank
    @Size(max = 50)
    private String role;

    @Size(max = 50)
    private String civilstatus;

    @Size(max = 100)
    private String city;

    @Size(max = 200)
    private String address;

    @Size(max = 20)
    private String cellnumber;

    @NotBlank
    @Size(max = 100)
    private String email;

    @NotNull
    private Boolean googleauth;

    @Size(max = 100)
    private String googleid;

    @Size(max = 100)
    private String googleemail;

    @Size(max = 50)
    private String username;

    @NotBlank
    @Size(max = 20)
    private String status;

    // createdat se setea internamente, no es obligatorio en el request
    private String createdat;

    // walletid puede ser null
    private Long walletid;

    @NotNull
    private Boolean isuserinclub;

    @NotNull
    private Integer rewardpoints;
}
