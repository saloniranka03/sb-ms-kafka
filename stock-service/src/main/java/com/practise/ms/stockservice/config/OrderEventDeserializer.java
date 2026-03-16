package com.practise.ms.stockservice.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.practise.ms.basedomains.dto.OrderEvent;
import org.apache.kafka.common.serialization.Deserializer;

public class OrderEventDeserializer implements Deserializer<OrderEvent> {

    private final ObjectMapper objectMapper = new ObjectMapper();

    //Kafka stores and transfers everything as raw bytes (byte[]).
    //The deserialize() method converts those raw bytes back into a Java OrderEvent object.
    @Override
    public OrderEvent deserialize(String topic, byte[] data) {
        try {
            return objectMapper.readValue(data, OrderEvent.class);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to deserialize OrderEvent", e);
        }
    }
}