package world.inclub.account.domain.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyResponseDto {
    private Long currencyId;
    private String code;
    private String name;
    private String symbol;
    private Boolean isActive;
}

