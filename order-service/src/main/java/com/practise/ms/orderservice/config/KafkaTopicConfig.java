package com.practise.ms.orderservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
    @Value("${spring.kafka.topic.name}")
    private String kafkaTopicName;

    //spring bean for Kafka Topic with default partition
    //default partition as per server.properties => num.partitions=1
    @Bean
    public NewTopic topicInKafkaOrderService() {
        return TopicBuilder
                .name(kafkaTopicName)
                //.partitions(3)
                .build();

    }//topic
}
