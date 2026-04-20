package com.example.skeleton.kafka;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.kafka.support.Acknowledgment;

@Component
public class ConsumerSkeleton {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ConsumerSkeleton(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "orders")
    public void listen(ConsumerRecord<String, String> record, Acknowledgment ack) {
        try {
            // process record
            ack.acknowledge();
        } catch (Exception ex) {
            kafkaTemplate.send("orders.DLQ", record.value());
        }
    }
}
