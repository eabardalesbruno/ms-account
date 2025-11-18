package world.inclub.account.domain.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentType {
    private Long id;
    private String name;
    private Long idcountry;
}
