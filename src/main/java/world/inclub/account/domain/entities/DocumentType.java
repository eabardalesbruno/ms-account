package world.inclub.account.domain.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table(name = "document_types")
public class DocumentType {
    @Id
    @Column("id")
    private Long id;

    @Column("name")
    private String name;

    @Column("idcountry")
    private Long idcountry;
}
