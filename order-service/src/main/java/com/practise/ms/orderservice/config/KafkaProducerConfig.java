package com.practise.ms.orderservice.config;


import com.practise.ms.basedomains.dto.OrderEvent;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;

//this class sets up Kafka beans - sets up the Kafka producer infrastructure
//tells Spring how to connect to Kafka and how to convert Java objects into bytes before sending.
@Configuration
public class KafkaProducerConfig {

    @Value("${spring.kafka.producer.bootstrap-servers}")
    private String bootstrapServers;


    /*Factory that creates Kafka producers : <String, OrderEvent> means:
    String = type of message Key
    OrderEvent = type of message Value*/
    @Bean
    public ProducerFactory<String, OrderEvent> producerFactory() {

        Map<String, Object> configProps = new HashMap<>();
        // → WHERE is Kafka? localhost:9092
        configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        // → HOW to serialize KEY? convert String → bytes
        configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);

        // → HOW to serialize VALUE? convert OrderEvent → bytes
        //JsonSerializer is deprecated in Spring Kafka 4.0
        //configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);
        configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, OrderEventSerializer.class); // ✅ custom

        return new DefaultKafkaProducerFactory<>(configProps);
    }

    @Bean
    public KafkaTemplate<String, OrderEvent> kafkaTemplate() {
        return new KafkaTemplate<>(producerFactory());
    }
}