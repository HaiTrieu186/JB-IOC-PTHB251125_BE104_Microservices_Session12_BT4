package re.edu.orderservice.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderEvent {
    private String orderId;
    private String medicineId;
    private Long quantity;
    private LocalDateTime timestamp = LocalDateTime.now();
}
