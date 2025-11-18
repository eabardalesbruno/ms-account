package world.inclub.account.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {

    private Long id;
    private String accountNumber;
    private String accountType;
    private Double balance;
    private LocalDateTime createdDate;

}
