package com.example.sqs.consumer;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

@Service
public class SqsPoller {

    @Autowired private SqsClient sqs;
    @Value("${sqs.queueUrl}") private String queueUrl;
    @Value("${sqs.dlqUrl}") private String dlqUrl;

    // poll every 60 seconds
    @Scheduled(fixedRate = 60000, initialDelay = 5000)
    public void pollMessages() {
        try {
            ReceiveMessageResponse response = sqs.receiveMessage(
                    ReceiveMessageRequest.builder()
                            .queueUrl(queueUrl)
                            .maxNumberOfMessages(5)
                            .waitTimeSeconds(5)
                            .build());

            if (response.messages().isEmpty()) {
                System.out.println("⏰ No messages found this minute");
                return;
            }

            for (Message msg : response.messages()) {
                System.out.println("📩 Received: " + msg.body());
                try {
                    // simulate logic
                    if (msg.body().contains("error")) {
                        throw new RuntimeException("Permanent error");
                    }

                    System.out.println("✅ Processed: " + msg.body());
                    sqs.deleteMessage(DeleteMessageRequest.builder()
                            .queueUrl(queueUrl)
                            .receiptHandle(msg.receiptHandle())
                            .build());
                } catch (Exception ex) {
                    System.out.println("💀 Failure: " + ex.getMessage());
                    // move to DLQ
                    sqs.sendMessage(SendMessageRequest.builder()
                            .queueUrl(dlqUrl)
                            .messageBody(msg.body())
                            .build());
                    // delete from main queue
                    sqs.deleteMessage(DeleteMessageRequest.builder()
                            .queueUrl(queueUrl)
                            .receiptHandle(msg.receiptHandle())
                            .build());
                }
            }
        } catch (Exception e) {
            System.err.println("Polling failed: " + e.getMessage());
        }
    }
}
