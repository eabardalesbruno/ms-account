package world.inclub.account.domain.dtos.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CountryRequestDto {
    private Long idCountry;
    private String name;
    private String iso;
    private String nicename;
    private String iso3;
    private Integer numcode;
    private Integer phonecode;
    private String symbol;
    private String courtesy;
}
