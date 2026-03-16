package com.practise.ms.stockservice.kafka;

import com.practise.ms.basedomains.dto.OrderEvent;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderConsumer {
    @PostConstruct
    public void init() {
        log.info("✅ OrderConsumer initialized and listening...");
    }

    @KafkaListener(
            topics = "${spring.kafka.topic.name}",
            groupId ="${spring.kafka.consumer.group.id}"
    )
    public void consume(OrderEvent orderEvent) {
        log.info(String.format("Order event received in stock service : %s",orderEvent.toString()));
    }//consume

}
