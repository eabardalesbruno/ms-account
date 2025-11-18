package world.inclub.account.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("user_clients")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserClient {
    @Id
    @Column("id")
    private Long id;

    @Column("register_type_id")
    private Integer registerTypeId;

    @Column("user_level_id")
    private Integer userLevelId;

    @Column("country_id")
    private Integer countryId;

    @Column("gender_id")
    private Integer genderId;

    @Column("code_user")
    private String codeUser;

    @Column("first_name")
    private String firstName;

    @Column("last_name")
    private String lastName;

    @Column("document_type_id")
    private Integer documentTypeId;

    @Column("document_number")
    private String documentNumber;

    @Column("birth_date")
    private LocalDateTime birthDate;

    @Column("role")
    private Integer role;

    @Column("civil_status")
    private String civilStatus;

    @Column("city")
    private String city;

    @Column("address")
    private String address;

    @Column("cell_number")
    private String cellNumber;

    @Column("email")
    private String email;

    @Column("password")
    private String password;

    @Column("google_auth")
    private String googleAuth;

    @Column("google_id")
    private String googleId;

    @Column("google_email")
    private String googleEmail;

    @Column("user_name")
    private String userName;

    @Column("status")
    private String status;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("wallet_id")
    private Integer walletId;

    @Column("is_user_in_club")
    private Boolean isUserInClub;

    @Column("reward_points")
    private BigDecimal rewardPoints;

    @Column("is_must_change_password")
    private Boolean isMustChangePassword;

    @Column("user_type_id")
    private Integer userTypeId;
}
