package world.inclub.account.domain.mappers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import world.inclub.account.domain.dtos.request.userclientRequestDto;
import world.inclub.account.domain.dtos.response.UserclientResponseDto;
import world.inclub.account.domain.entities.UserClient;
import world.inclub.account.domain.port.mapper.UserClientMapper;

@Component
public class UserClientMapperImpl implements UserClientMapper {
    private static final Logger logger = LoggerFactory.getLogger(UserClientMapperImpl.class);


    @Override
    public UserClient toEntity(userclientRequestDto dto) {
        if (dto == null) {
            logger.error("[MAPPER] El DTO recibido es null");
            return null;
        }
        try {
            // Log seguro sin mostrar el password
            logger.info("[MAPPER] Datos recibidos para toEntity (sin password): userclientRequestDto(userclientid={}, registertypeid={}, userlevelid={}, idcountry={}, genderid={}, codeuser={}, firstname={}, lastname={}, documenttypeid={}, documentnumber={}, birthdate={}, role={}, civilstatus={}, city={}, address={}, cellnumber={}, email={}, googleauth={}, googleid={}, googleemail={}, username={}, status={}, createdat={}, walletid={}, isuserinclub={}, rewardpoints={}",
                dto.getUserclientid(), dto.getRegistertypeid(), dto.getUserlevelid(), dto.getIdcountry(), dto.getGenderid(), dto.getCodeuser(), dto.getFirstname(), dto.getLastname(), dto.getDocumenttypeid(), dto.getDocumentnumber(), dto.getBirthdate(), dto.getRole(), dto.getCivilstatus(), dto.getCity(), dto.getAddress(), dto.getCellnumber(), dto.getEmail(), dto.getGoogleauth(), dto.getGoogleid(), dto.getGoogleemail(), dto.getUsername(), dto.getStatus(), dto.getCreatedat(), dto.getWalletid(), dto.getIsuserinclub(), dto.getRewardpoints());
            Integer roleInt = null;
            if (dto.getRole() != null) {
                try {
                    roleInt = Integer.valueOf(dto.getRole());
                } catch (Exception e) {
                    logger.error("[MAPPER] Error al convertir role a Integer: {}", dto.getRole(), e);
                }
            }
            String googleauthStr = dto.getGoogleauth() != null ? String.valueOf(dto.getGoogleauth()) : null;
            java.math.BigDecimal rewardpointsBD = null;
            if (dto.getRewardpoints() != null) {
                try {
                    rewardpointsBD = new java.math.BigDecimal(dto.getRewardpoints().toString());
                } catch (Exception e) {
                    logger.error("[MAPPER] Error al convertir rewardpoints a BigDecimal: {}", dto.getRewardpoints(), e);
                }
            }
            java.time.LocalDateTime birthdate = null;
            if (dto.getBirthdate() != null && !dto.getBirthdate().isEmpty()) {
                try {
                    birthdate = java.time.LocalDate.parse(dto.getBirthdate()).atStartOfDay();
                } catch (Exception e) {
                    logger.error("[MAPPER] Error al convertir birthdate a LocalDateTime: {}", dto.getBirthdate(), e);
                }
            }
            logger.info("[MAPPER] Valores convertidos: roleInt={}, googleauthStr={}, rewardpointsBD={}, birthdate={}", roleInt, googleauthStr, rewardpointsBD, birthdate);
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String rawPassword = "123456";
            String encodedPassword = encoder.encode(rawPassword);
            Long userclientid = dto.getUserclientid();
            if (userclientid == null) {
                // Genera un valor único usando timestamp (puedes cambiar por UUID si prefieres)
                userclientid = System.currentTimeMillis();
            }
            UserClient.UserClientBuilder builder = UserClient.builder()
                    .id(userclientid)
                    .registerTypeId(dto.getRegistertypeid())
                    .userLevelId(dto.getUserlevelid())
                    .countryId(dto.getIdcountry())
                    .genderId(dto.getGenderid())
                    .codeUser(dto.getCodeuser())
                    .firstName(dto.getFirstname())
                    .lastName(dto.getLastname())
                    .documentTypeId(dto.getDocumenttypeid())
                    .documentNumber(dto.getDocumentnumber())
                    .birthDate(birthdate)
                    .role(roleInt)
                    .civilStatus(dto.getCivilstatus())
                    .city(dto.getCity())
                    .address(dto.getAddress())
                    .cellNumber(dto.getCellnumber())
                    .email(dto.getEmail())
                    .password(encodedPassword)
                    .googleAuth(googleauthStr)
                    .googleId(dto.getGoogleid())
                    .googleEmail(dto.getGoogleemail())
                    .userName(dto.getUsername())
                    .status(dto.getStatus())
                    .createdAt(dto.getCreatedat() != null && !dto.getCreatedat().isEmpty() ? java.time.LocalDateTime.parse(dto.getCreatedat()) : null)
                    .walletId(dto.getWalletid() != null ? dto.getWalletid().intValue() : null)
                    .isUserInClub(dto.getIsuserinclub())
                    .rewardPoints(rewardpointsBD)
                    .isMustChangePassword(true);
            return builder.build();
        } catch (Exception e) {
            logger.error("[MAPPER] Excepción inesperada en toEntity: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public UserclientResponseDto toResponseDto(UserClient entity) {
        if (entity == null) {
            return null;
        }
        return UserclientResponseDto.builder()
                .userclientid(entity.getId())
                .registertypeid(entity.getRegisterTypeId())
                .userlevelid(entity.getUserLevelId())
                .idcountry(entity.getCountryId())
                .genderid(entity.getGenderId())
                .codeuser(entity.getCodeUser())
                .firstname(entity.getFirstName())
                .lastname(entity.getLastName())
                .documenttypeid(entity.getDocumentTypeId())
                .documentnumber(entity.getDocumentNumber())
                .birthdate(entity.getBirthDate() != null ? entity.getBirthDate().toLocalDate().toString() : null)
                .role(entity.getRole() != null ? entity.getRole().toString() : null)
                .civilstatus(entity.getCivilStatus())
                .city(entity.getCity())
                .address(entity.getAddress())
                .cellnumber(entity.getCellNumber())
                .email(entity.getEmail())
                .googleauth(entity.getGoogleAuth() != null ? Boolean.valueOf(entity.getGoogleAuth()) : null)
                .googleid(entity.getGoogleId())
                .googleemail(entity.getGoogleEmail())
                .username(entity.getUserName())
                .status(entity.getStatus())
                .createdat(entity.getCreatedAt() != null ? entity.getCreatedAt().toString() : null)
                .walletid(entity.getWalletId() != null ? entity.getWalletId().longValue() : null)
                .isuserinclub(entity.getIsUserInClub())
                .rewardpoints(entity.getRewardPoints() != null ? entity.getRewardPoints().intValue() : null)
                .build();
    }
}
