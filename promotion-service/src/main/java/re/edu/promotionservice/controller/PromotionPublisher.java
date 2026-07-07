package re.edu.promotionservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import re.edu.promotionservice.dto.event.PromotionUpdateEvent;
import tools.jackson.databind.ObjectMapper;


import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class PromotionPublisher {
    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;
    private static final String PROMOTION_CHANNEL = "promotion-updates";

    public void publishPromotionUpdate(Long productId, String promotionName,
                                       java.math.BigDecimal discountPrice) {
        try {
            PromotionUpdateEvent event = PromotionUpdateEvent.builder()
                    .productId(productId)
                    .promotionName(promotionName)
                    .discountPrice(discountPrice)
                    .updatedAt(LocalDateTime.now())
                    .build();

            String messageJson = objectMapper.writeValueAsString(event);

            // Publish message to Redis Pub/Sub
            redisTemplate.convertAndSend(PROMOTION_CHANNEL, messageJson);

            log.info("✅ Published promotion update for productId: {} with message: {}", productId, messageJson);
        } catch (Exception e) {
            log.error("❌ Failed to publish promotion update for productId: {}", productId, e);
            throw new RuntimeException("Failed to publish promotion update", e);
        }
    }
}