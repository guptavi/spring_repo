package com.example.skeleton.resilience;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.CompletableFuture;

@Service
public class ServiceA {

    private final RestTemplate restTemplate = new RestTemplate();

    @CircuitBreaker(name = "serviceB", fallbackMethod = "fallback")
    @Bulkhead(name = "serviceB")
    @TimeLimiter(name = "serviceB")
    public CompletableFuture<String> callServiceB() {
        return CompletableFuture.supplyAsync(() ->
                restTemplate.getForObject("http://localhost:8081/api/hello", String.class));
    }

    public CompletableFuture<String> fallback(Throwable t) {
        return CompletableFuture.completedFuture("Service B unavailable");
    }
}
