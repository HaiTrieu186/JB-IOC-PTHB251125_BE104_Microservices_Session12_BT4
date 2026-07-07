package re.edu.inventoryservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import re.edu.inventoryservice.dto.event.OrderCreatedEvent;
import re.edu.inventoryservice.service.impl.InventoryService;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
@RequiredArgsConstructor
public class InventoryConsumer {
    private final ObjectMapper objectMapper;
    private final InventoryService inventoryService;

    // Tao phuong thuc lang nghe
    @KafkaListener(
            topics = "order-events",
            groupId = "inventory-group"
    )
    public void ConsumerStockEvents(
            String data
    ){
        // Chuyển đổi String JSON sang Object
        OrderCreatedEvent orderCreatedEvent= objectMapper.readValue(data, OrderCreatedEvent.class);

        // Gọi Service để xử lý nghiệp vụ trừ kho
        inventoryService.updateStock(
                orderCreatedEvent.getProductId(),
                orderCreatedEvent.getQuantityChange()
        );

        log.info("Receiving Data Order from UserId: {}....", orderCreatedEvent.getUserId());
        log.info("Logging info: Data = {}", orderCreatedEvent.toString());
        log.info("Handle Other Action");
    }
}
