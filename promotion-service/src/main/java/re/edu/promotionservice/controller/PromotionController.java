package re.edu.promotionservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.promotionservice.dto.request.PromotionUpdateRequest;
import re.edu.promotionservice.dto.response.ApiResponse;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/promotions")
public class PromotionController {
    private final PromotionPublisher promotionPublisher;

    @PostMapping("/update")
    public ResponseEntity<?> updatePromotion(
            @RequestBody PromotionUpdateRequest request
    ) {
        promotionPublisher.publishPromotionUpdate(
                request.getProductId(),
                request.getPromotionName(),
                request.getDiscountPrice()
        );

        ApiResponse<String> response = ApiResponse.<String>builder()
                .status(200)
                .message("Promotion update published successfully!")
                .data("Product ID: " + request.getProductId() + " has been notified")
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }
}