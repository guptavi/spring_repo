package com.example.skeleton.jpa;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Component
public class OutboxPoller {

    private final OutboxRepository repo;
    private final org.springframework.kafka.core.KafkaTemplate<String, String> kafkaTemplate;

    public OutboxPoller(OutboxRepository repo, org.springframework.kafka.core.KafkaTemplate<String, String> kafkaTemplate) {
        this.repo = repo;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 2000)
    @Transactional
    public void publish() {
        List<OutboxEvent> events = repo.findTop100ByPublishedFalse();
        for (OutboxEvent e : events) {
            kafkaTemplate.send("events", e.getPayload());
            e.setPublished(true);
            repo.save(e);
        }
    }
}
