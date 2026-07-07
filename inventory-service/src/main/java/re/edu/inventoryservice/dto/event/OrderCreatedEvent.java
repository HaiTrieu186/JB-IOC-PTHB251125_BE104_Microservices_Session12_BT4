package re.edu.inventoryservice.dto.event;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCreatedEvent {
    private Long productId;
    private int quantityChange;
    private LocalDateTime timestamp;
    private Long userId;
}