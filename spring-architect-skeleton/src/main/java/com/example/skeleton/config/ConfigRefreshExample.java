package com.example.skeleton.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@RefreshScope
@Component
public class ConfigRefreshExample {

    @Value("${timeout.value:5000}")
    private int timeoutValue;

    public int getTimeoutValue() { return timeoutValue; }
}
