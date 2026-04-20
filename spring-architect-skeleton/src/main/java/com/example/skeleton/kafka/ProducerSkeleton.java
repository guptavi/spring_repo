package com.example.skeleton.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProducerSkeleton {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ProducerSkeleton(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(String topic, String payload) {
        kafkaTemplate.send(topic, payload);
    }
}
