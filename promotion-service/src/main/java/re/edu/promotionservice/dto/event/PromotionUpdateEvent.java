package re.edu.promotionservice.dto.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PromotionUpdateEvent implements Serializable {
    private Long productId;
    private String promotionName;
    private BigDecimal discountPrice;
    private LocalDateTime updatedAt;
}