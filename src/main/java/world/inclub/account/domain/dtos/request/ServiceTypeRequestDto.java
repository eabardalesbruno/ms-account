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
public class ServiceTypeRequestDto {
    
    @NotBlank(message = "Code no puede estar vacío")
    @Size(max = 20, message = "Code no puede exceder 20 caracteres")
    private String code;
    
    @NotBlank(message = "Name no puede estar vacío")
    @Size(max = 100, message = "Name no puede exceder 100 caracteres")
    private String name;
    
    @Size(max = 255, message = "Description no puede exceder 255 caracteres")
    private String description;
    
    @NotNull(message = "IsActive no puede ser nulo")
    private Boolean isActive;
}
