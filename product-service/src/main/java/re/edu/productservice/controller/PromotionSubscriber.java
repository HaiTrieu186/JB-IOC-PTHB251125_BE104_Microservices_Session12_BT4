package re.edu.productservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
@Slf4j
public class PromotionSubscriber implements MessageListener {
    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    @Override
    public void onMessage(Message message, byte[] pattern) {
        try {
            String messageBody = new String(message.getBody());
            log.info("📨 Received message from Redis Pub/Sub: {}", messageBody);

            // Parse JSON message to extract productId
            JsonNode jsonNode = objectMapper.readTree(messageBody);
            Long productId = jsonNode.get("productId").asLong();

            // Delete cache for this product
            String cacheKey = "products::" + productId;
            redisTemplate.delete(cacheKey);

            // Also try alternative cache key format
            String altCacheKey = "products#" + productId;
            redisTemplate.delete(altCacheKey);

            log.info("✅ Cache deleted for product ID: {} with key: {}", productId, cacheKey);
            log.info("✅ Promotion update processed successfully at: {}", jsonNode.get("updatedAt"));

        } catch (Exception e) {
            log.error("❌ Error processing promotion message: ", e);
        }
    }
}