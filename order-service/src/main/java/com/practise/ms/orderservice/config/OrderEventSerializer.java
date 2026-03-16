package com.practise.ms.orderservice.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.practise.ms.basedomains.dto.OrderEvent;
import org.apache.kafka.common.serialization.Serializer;

public class OrderEventSerializer implements Serializer<OrderEvent> {

    private final ObjectMapper objectMapper = new ObjectMapper();

    //serialize() → Object to bytes
    @Override
    public byte[] serialize(String topic, OrderEvent data) {
        try {
            return objectMapper.writeValueAsBytes(data);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to serialize OrderEvent", e);
        }
    }
}