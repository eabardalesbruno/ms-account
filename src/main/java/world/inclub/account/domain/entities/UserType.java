package world.inclub.account.domain.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("user_types")
public class UserType {
    @Id
    @Column("id")
    private Long id;

    @Column("type_id")
    private Long typeId;

    @Column("user_client_id")
    private Long userClientId;

    @Column("type_name")
    private String typeName;
}
