package com.example.sqs.producer;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sqs")
public class SqsProducer {

    private final SqsProducerService sqsProducerService;

    public SqsProducer(SqsProducerService sqsProducerService) {
        this.sqsProducerService = sqsProducerService;
    }

    @PostMapping(value = "/send", consumes = MediaType.TEXT_PLAIN_VALUE)
    public String send(@RequestBody String body) {
        return sqsProducerService.sendMessage(body);
    }
}
