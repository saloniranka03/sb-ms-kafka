package com.practise.ms.orderservice.kafka;

import com.practise.ms.basedomains.dto.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
@Slf4j //from lombok
public class OrderProducer {

    // → The Kafka topic bean created in KafkaTopicConfig
    // → Used to get topic NAME dynamically
    private final NewTopic topicInKafkaOrderService;

    //→ Main Kafka class for SENDING messages, Created in KafkaProducerConfig
    //key: String, value: OrderEvent
    private KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public OrderProducer(NewTopic topicInKafkaOrderService, KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.topicInKafkaOrderService = topicInKafkaOrderService;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(OrderEvent orderEvent) {
        log.info(String.format("Order event : %s", orderEvent.toString()));

        //create message
        Message<OrderEvent> message = MessageBuilder
                .withPayload(orderEvent) // 1. set the message body
                .setHeader(KafkaHeaders.TOPIC, topicInKafkaOrderService.name()) // 2. set topic name
                .build();    // 3. build the message

        //sends message to Kafka topic
        kafkaTemplate.send(message);
    }//sendMessage
}
