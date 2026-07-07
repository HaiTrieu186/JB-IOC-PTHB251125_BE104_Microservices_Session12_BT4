package re.edu.orderservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderProducer pharmacyProducer;

    @GetMapping
    public ResponseEntity<String> sendEvent(
        @RequestParam(defaultValue = "1") Long productId,
        @RequestParam(defaultValue = "1") int quantity,
        @RequestParam(defaultValue = "1") Long userId
    ){

        pharmacyProducer.sendOrderEvent(
                productId,
                quantity,
                userId
        );

        return  ResponseEntity.ok().body("success");
    }
}
