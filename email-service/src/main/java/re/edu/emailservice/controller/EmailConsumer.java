package re.edu.emailservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import re.edu.emailservice.dto.event.OrderCreatedEvent;
import tools.jackson.databind.ObjectMapper;

@Component
@Slf4j
@RequiredArgsConstructor
public class EmailConsumer {
    private final ObjectMapper objectMapper;

    // Tao phuong thuc lang nghe
    @KafkaListener(
            topics = "order-events",
            groupId = "email-group"
    )
    public void ConsumerStockEvents(
            String data
    ){
        // Chuyển đổi String JSON sang Object
        OrderCreatedEvent orderCreatedEvent= objectMapper.readValue(data, OrderCreatedEvent.class);


        log.info("Receiving Data....");
        log.info("Logging info: Data = {}", orderCreatedEvent.toString());
        log.info("Handle Other Action");
        log.info("Đã gửi email thông báo tới khách hàng UserId: {} !!!!!!", orderCreatedEvent.getUserId());
    }
}
