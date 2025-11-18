package world.inclub.account.infraestructure.postgres.repository;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.UserClient;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface IUserClientRepository extends R2dbcRepository<UserClient, Long> {
    Mono<UserClient> findByEmail(String email);
    Mono<UserClient> findByUserName(String userName);

    Flux<UserClient> findByIsUserInClub(Boolean isUserInClub);

    @Query("""
        UPDATE user_clients SET
            register_type_id = $1,
            user_level_id = $2,
            country_id = $3,
            gender_id = $4,
            code_user = $5,
            first_name = $6,
            last_name = $7,
            document_type_id = $8,
            document_number = $9,
            birth_date = $10,
            role = $11,
            civil_status = $12,
            city = $13,
            address = $14,
            cell_number = $15,
            email = $16,
            google_auth = $17,
            google_id = $18,
            google_email = $19,
            user_name = $20,
            status = $21,
            created_at = $22,
            wallet_id = $23,
            is_user_in_club = $24,
            reward_points = $25
        WHERE id = $26
        RETURNING *
    """)
    Mono<UserClient> updateUserClient(
            Integer registerTypeId,
            Integer userLevelId,
            Integer countryId,
            Integer genderId,
            String codeUser,
            String firstName,
            String lastName,
            Integer documentTypeId,
            String documentNumber,
            LocalDateTime birthDate,
            Integer role,
            String civilStatus,
            String city,
            String address,
            String cellNumber,
            String email,
            String googleAuth,
            String googleId,
            String googleEmail,
            String userName,
            String status,
            LocalDateTime createdAt,
            Integer walletId,
            Boolean isUserInClub,
            BigDecimal rewardPoints,
            Integer id
    );
}
