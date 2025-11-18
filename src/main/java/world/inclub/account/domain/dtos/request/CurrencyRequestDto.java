package world.inclub.account.domain.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyRequestDto {
    
    @NotBlank(message = "Code no puede estar vacío")
    @Size(max = 10, message = "Code no puede exceder 10 caracteres")
    private String code;
    
    @NotBlank(message = "Name no puede estar vacío")
    @Size(max = 100, message = "Name no puede exceder 100 caracteres")
    private String name;
    
    @NotBlank(message = "Symbol no puede estar vacío")
    @Size(max = 10, message = "Symbol no puede exceder 10 caracteres")
    private String symbol;
    
    @NotNull(message = "IsActive no puede ser nulo")
    private Boolean isActive;
}
