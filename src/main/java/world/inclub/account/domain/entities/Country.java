package world.inclub.account.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;


@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table("countries")
public class Country {
    @Id
    @Column("id")
    private Long id;
    @Column("iso")
    private String iso;
    @Column("name")
    private String name;
    @Column("nice_name")
    private String niceName;
    @Column("iso3")
    private String iso3;
    @Column("num_code")
    private Integer numCode;
    @Column("phone_code")
    private Integer phoneCode;
    @Column("symbol")
    private String symbol;
    @Column("courtesy")
    private String courtesy;

}
