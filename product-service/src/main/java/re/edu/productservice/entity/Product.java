package re.edu.productservice.entity;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product implements Serializable {
    private Long id;
    private String code;
    private String name;
    private String unit;
    private BigDecimal price;
}