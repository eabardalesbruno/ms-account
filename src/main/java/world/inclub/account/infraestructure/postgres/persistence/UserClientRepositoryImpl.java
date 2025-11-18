package world.inclub.account.infraestructure.postgres.persistence;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import world.inclub.account.domain.entities.UserClient;
import world.inclub.account.domain.port.repository.UserClientRepositoryPort;
import world.inclub.account.infraestructure.postgres.repository.IUserClientRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Repository("userClientRepositoryImplReactive")
@RequiredArgsConstructor
public class UserClientRepositoryImpl implements UserClientRepositoryPort {
    private static final Logger logger = LoggerFactory.getLogger(UserClientRepositoryImpl.class);
    private final IUserClientRepository userClientRepository;

    @Override
    public Mono<UserClient> findById(Long userclientid) {
        return userClientRepository.findById(userclientid);
    }

    @Override
    public Flux<UserClient> findAll() {
        return userClientRepository.findAll();
    }

    @Override
    public Mono<UserClient> findByEmail(String email) {
        return userClientRepository.findByEmail(email);
    }

    @Override
    public Mono<UserClient> findByUsername(String username) {
        // Cambia findByUsername por findByUserName para que coincida con el método correcto en IUserClientRepository
        return userClientRepository.findByUserName(username);
    }

    @Override
    public Flux<UserClient> findByIsUserInClub(Boolean isUserInClub) {
        // Cambia findByIsuserinclub por findByIsUserInClub para que coincida con el método correcto en IUserClientRepository
        return userClientRepository.findByIsUserInClub(isUserInClub);
    }

    @Override
    public Mono<UserClient> save(UserClient userClient) {
        return userClientRepository.save(userClient);
    }

    @Override
    public Mono<UserClient> update(UserClient userClient) {
        logger.info("Iniciando actualización de UserClient con ID: {}", userClient.getId());
        logger.debug("Datos recibidos para actualización: {}", userClient);
        if (userClient.getId() == null) {
            logger.error("id es null en update");
            return Mono.error(new IllegalArgumentException("id no puede ser null"));
        }

        LocalDateTime birthDate = null;
        Object birthDateObj = userClient.getBirthDate();
        if (birthDateObj != null) {
            if (birthDateObj instanceof LocalDateTime) {
                birthDate = (LocalDateTime) birthDateObj;
            } else if (birthDateObj instanceof String) {
                try {
                    birthDate = LocalDate.parse((String) birthDateObj).atStartOfDay();
                } catch (Exception e) {
                    logger.error("Error al convertir birthDate a LocalDateTime: {}", birthDateObj);
                }
            }
        }
        // createdAt: puede venir como LocalDateTime
        LocalDateTime createdAt = userClient.getCreatedAt();
        Integer walletId = userClient.getWalletId();
        Integer userclientidInt = userClient.getId() != null ? userClient.getId().intValue() : null;
        // role: puede venir como String o Integer
        Integer roleInt = null;
        Object roleObj = userClient.getRole();
        if (roleObj != null) {
            if (roleObj instanceof Integer) {
                roleInt = (Integer) roleObj;
            } else if (roleObj instanceof String) {
                try {
                    roleInt = Integer.valueOf((String) roleObj);
                } catch (Exception e) {
                    logger.error("Error al convertir role a Integer: {}", roleObj);
                }
            }
        }
        // rewardPoints: puede venir como Integer o BigDecimal
        BigDecimal rewardPoints = null;
        Object rewardObj = userClient.getRewardPoints();
        if (rewardObj != null) {
            if (rewardObj instanceof BigDecimal) {
                rewardPoints = (BigDecimal) rewardObj;
            } else if (rewardObj instanceof Integer) {
                rewardPoints = BigDecimal.valueOf((Integer) rewardObj);
            } else if (rewardObj instanceof String) {
                try {
                    rewardPoints = new BigDecimal((String) rewardObj);
                } catch (Exception e) {
                    logger.error("Error al convertir rewardPoints a BigDecimal: {}", rewardObj);
                }
            }
        }
        // googleAuth: puede venir como Boolean o String
        String googleAuthStr = null;
        Object googleAuthObj = userClient.getGoogleAuth();
        if (googleAuthObj != null) {
            if (googleAuthObj instanceof Boolean) {
                googleAuthStr = ((Boolean) googleAuthObj) ? "true" : "false";
            } else {
                googleAuthStr = String.valueOf(googleAuthObj);
            }
        }
        // isUserInClub: debe ser Boolean
        Boolean isUserInClubBool = null;
        Object isUserInClubObj = userClient.getIsUserInClub();
        if (isUserInClubObj != null) {
            if (isUserInClubObj instanceof Boolean) {
                isUserInClubBool = (Boolean) isUserInClubObj;
            } else if (isUserInClubObj instanceof String) {
                isUserInClubBool = Boolean.valueOf((String) isUserInClubObj);
            } else if (isUserInClubObj instanceof Integer) {
                isUserInClubBool = ((Integer) isUserInClubObj) != 0;
            }
        }
        // Asegurar que los campos String sean String
        String codeUser = userClient.getCodeUser() != null ? String.valueOf(userClient.getCodeUser()) : null;
        String firstName = userClient.getFirstName() != null ? String.valueOf(userClient.getFirstName()) : null;
        String lastName = userClient.getLastName() != null ? String.valueOf(userClient.getLastName()) : null;
        String documentNumber = userClient.getDocumentNumber() != null ? String.valueOf(userClient.getDocumentNumber()) : null;
        String civilStatus = userClient.getCivilStatus() != null ? String.valueOf(userClient.getCivilStatus()) : null;
        String city = userClient.getCity() != null ? String.valueOf(userClient.getCity()) : null;
        String address = userClient.getAddress() != null ? String.valueOf(userClient.getAddress()) : null;
        String cellNumber = userClient.getCellNumber() != null ? String.valueOf(userClient.getCellNumber()) : null;
        String email = userClient.getEmail() != null ? String.valueOf(userClient.getEmail()) : null;
        String googleId = userClient.getGoogleId() != null ? String.valueOf(userClient.getGoogleId()) : null;
        String googleEmail = userClient.getGoogleEmail() != null ? String.valueOf(userClient.getGoogleEmail()) : null;
        String userName = userClient.getUserName() != null ? String.valueOf(userClient.getUserName()) : null;
        String status = userClient.getStatus() != null ? String.valueOf(userClient.getStatus()) : null;
        logger.info("Valores convertidos para updateUserClient: birthDate={}, createdAt={}, walletId={}, userclientidInt={}, roleInt={}, rewardPoints={}, googleAuthStr={}, isUserInClubBool={}", birthDate, createdAt, walletId, userclientidInt, roleInt, rewardPoints, googleAuthStr, isUserInClubBool);
        try {
            return userClientRepository.updateUserClient(
                userClient.getRegisterTypeId(),
                userClient.getUserLevelId(),
                userClient.getCountryId(),
                userClient.getGenderId(),
                codeUser,
                firstName,
                lastName,
                userClient.getDocumentTypeId(),
                documentNumber,
                birthDate,
                roleInt,
                civilStatus,
                city,
                address,
                cellNumber,
                email,
                googleAuthStr,
                googleId,
                googleEmail,
                userName,
                status,
                createdAt,
                walletId,
                isUserInClubBool,
                rewardPoints,
                userclientidInt
            ).doOnError(e -> logger.error("Error en updateUserClient: {}", e.getMessage(), e));
        } catch (Exception e) {
            logger.error("Excepción inesperada en update: {}", e.getMessage(), e);
            return Mono.error(e);
        }
    }

    @Override
    public Mono<Void> deleteById(Long userclientid) {
        return userClientRepository.deleteById(userclientid);
    }
}
