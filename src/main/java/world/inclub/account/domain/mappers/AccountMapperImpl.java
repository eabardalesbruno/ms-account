package world.inclub.account.domain.mappers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import world.inclub.account.domain.dtos.account.UserClientDto;
import world.inclub.account.domain.dtos.request.CountryRequestDto;
import world.inclub.account.domain.dtos.response.CountryResponseDto;
import world.inclub.account.domain.entities.Country;
import world.inclub.account.domain.entities.UserClient;
import world.inclub.account.domain.port.mapper.AccountMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class AccountMapperImpl implements AccountMapper {
    private static final Logger logger = LoggerFactory.getLogger(AccountMapperImpl.class);
    private static final DateTimeFormatter[] DATE_FORMATTERS = {
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd"),
        DateTimeFormatter.ofPattern("dd/MM/yyyy")
    };

    @Override
    public UserClientDto toDto(UserClient entity) {
        if (entity == null) return null;
        UserClientDto dto = new UserClientDto();
        dto.setUserclientid(entity.getId());
        dto.setRegistertypeid(entity.getRegisterTypeId() != null ? entity.getRegisterTypeId().longValue() : null);
        dto.setUserlevelid(entity.getUserLevelId() != null ? entity.getUserLevelId().longValue() : null);
        dto.setIdcountry(entity.getCountryId() != null ? entity.getCountryId().longValue() : null);
        dto.setGenderid(entity.getGenderId() != null ? entity.getGenderId().longValue() : null);
        dto.setCodeuser(entity.getCodeUser());
        dto.setFirstname(entity.getFirstName());
        dto.setLastname(entity.getLastName());
        dto.setDocumenttypeid(entity.getDocumentTypeId() != null ? entity.getDocumentTypeId().longValue() : null);
        dto.setDocumentnumber(entity.getDocumentNumber());
        dto.setBirthdate(entity.getBirthDate() != null ? entity.getBirthDate().toLocalDate() : null);
        dto.setRole(entity.getRole() != null ? entity.getRole().toString() : null);
        dto.setCivilstatus(entity.getCivilStatus());
        dto.setCity(entity.getCity());
        dto.setAddress(entity.getAddress());
        dto.setCellnumber(entity.getCellNumber());
        dto.setEmail(entity.getEmail());
        // password no se mapea
        dto.setGoogleauth(entity.getGoogleAuth() != null ? Boolean.valueOf(entity.getGoogleAuth()) : null);
        dto.setGoogleid(entity.getGoogleId());
        dto.setGoogleemail(entity.getGoogleEmail());
        dto.setUsername(entity.getUserName());
        dto.setStatus(entity.getStatus());
        dto.setCreatedat(entity.getCreatedAt());
        dto.setWalletid(entity.getWalletId() != null ? entity.getWalletId().longValue() : null);
        dto.setIsuserinclub(entity.getIsUserInClub());
        dto.setRewardpoints(entity.getRewardPoints() != null ? entity.getRewardPoints().intValue() : null);
        return dto;
    }

    @Override
    public UserClient toEntity(UserClientDto dto) {
        if (dto == null) return null;
        LocalDateTime birthDate = dto.getBirthdate() != null ? dto.getBirthdate().atStartOfDay() : null;
        return UserClient.builder()
            .id(dto.getUserclientid())
            .registerTypeId(dto.getRegistertypeid() != null ? dto.getRegistertypeid().intValue() : null)
            .userLevelId(dto.getUserlevelid() != null ? dto.getUserlevelid().intValue() : null)
            .countryId(dto.getIdcountry() != null ? dto.getIdcountry().intValue() : null)
            .genderId(dto.getGenderid() != null ? dto.getGenderid().intValue() : null)
            .codeUser(dto.getCodeuser())
            .firstName(dto.getFirstname())
            .lastName(dto.getLastname())
            .documentTypeId(dto.getDocumenttypeid() != null ? dto.getDocumenttypeid().intValue() : null)
            .documentNumber(dto.getDocumentnumber())
            .birthDate(birthDate)
            .role(dto.getRole() != null ? Integer.valueOf(dto.getRole()) : null)
            .civilStatus(dto.getCivilstatus())
            .city(dto.getCity())
            .address(dto.getAddress())
            .cellNumber(dto.getCellnumber())
            .email(dto.getEmail())
            // password no se mapea
            .googleAuth(dto.getGoogleauth() != null ? String.valueOf(dto.getGoogleauth()) : null)
            .googleId(dto.getGoogleid())
            .googleEmail(dto.getGoogleemail())
            .userName(dto.getUsername())
            .status(dto.getStatus())
            .createdAt(LocalDateTime.now())
            .walletId(dto.getWalletid() != null ? dto.getWalletid().intValue() : null)
            .isUserInClub(dto.getIsuserinclub())
            .rewardPoints(dto.getRewardpoints() != null ? new java.math.BigDecimal(dto.getRewardpoints()) : null)
            .build();
    }

    @Override
    public CountryResponseDto toCountryResponseDto(Country country) {
        if (country == null) return null;
        CountryResponseDto dto = new CountryResponseDto();
        dto.setIdcountry(country.getId());
        dto.setName(country.getName());
        dto.setNumcode(country.getNumCode());
        dto.setPhonecode(country.getPhoneCode());
        return dto;
    }

    @Override
    public Country toCountryEntity(CountryRequestDto dto) {
        if (dto == null) return null;
        Country country = new Country();
        country.setName(dto.getName());
        country.setNumCode(dto.getNumcode());
        country.setPhoneCode(dto.getPhonecode());
        return country;
    }
}
