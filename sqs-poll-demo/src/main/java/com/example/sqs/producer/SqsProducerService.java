package com.example.sqs.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;

@Service
public class SqsProducerService {

    private final SqsClient sqsClient;
    private final String queueUrl;

    public SqsProducerService(SqsClient sqsClient, @Value("${sqs.queueUrl}") String queueUrl) {
        this.sqsClient = sqsClient;
        this.queueUrl = queueUrl;
    }

    public String sendMessage(String body) {
        sqsClient.sendMessage(SendMessageRequest.builder()
                .queueUrl(queueUrl)
                .messageBody(body)
                .build());
        System.out.println("Sent message: " + body);
        return "Message sent: " + body;
    }
}
