package world.inclub.account.domain.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Country {
    private Long idcountry;
    private String iso;
    private String name;
    private String nicename;
    private String iso3;
    private Integer numcode;
    private Integer phonecode;
    private String symbol;
    private String courtesy;
}
