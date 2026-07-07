package re.edu.inventoryservice.entity;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryStock {
    private Long id;
    private String productName;
    private int quantity;
}