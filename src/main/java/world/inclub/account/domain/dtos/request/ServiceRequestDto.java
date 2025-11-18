package world.inclub.account.domain.dtos.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceRequestDto {
    
    @JsonProperty("service_type_id")
    @NotNull(message = "Service Type ID no puede ser nulo")
    @Positive(message = "Service Type ID debe ser positivo")
    private Long serviceTypeId;
    
    @JsonProperty("product_id")
    @NotBlank(message = "Product ID no puede estar vacío")
    @Size(max = 100, message = "Product ID no puede exceder 100 caracteres")
    private String productId;
}
