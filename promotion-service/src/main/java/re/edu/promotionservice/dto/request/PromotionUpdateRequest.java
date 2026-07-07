package re.edu.promotionservice.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PromotionUpdateRequest {
    @NotNull(message = "Product ID cannot be null")
    private Long productId;

    @NotNull(message = "Promotion name cannot be null")
    private String promotionName;

    @NotNull(message = "Discount price cannot be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Discount price must be greater than zero")
    private BigDecimal discountPrice;
}