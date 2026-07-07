package re.edu.orderservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import re.edu.orderservice.dto.event.OrderCreatedEvent;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;


@Component // Service chuan hon
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendOrderEvent(
            Long prodcutId,
            int quantity,
            Long userId
    ){
        OrderCreatedEvent oce= new OrderCreatedEvent(
                prodcutId,quantity, LocalDateTime.now(),userId
        );


      String data = objectMapper.writeValueAsString(oce);
      log.info("Sending order event to Kafka with productId: {}", prodcutId);
      kafkaTemplate.send(
              "order-events",
              prodcutId.toString(),
              data);

      log.info("send data: {} event successfully !",data);
    }
}
