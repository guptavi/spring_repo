package com.example.skeleton.async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Async
    public void send(String to, String body) {
        // send email
    }
}
