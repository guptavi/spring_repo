package com.example.skeleton.webflux;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;
import org.springframework.http.codec.ServerSentEvent;

import java.time.Duration;

@RestController
public class SseController {

    private final Sinks.Many<String> sink = Sinks.many().multicast().onBackpressureBuffer();

    @GetMapping(value = "/prices", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> stream() {
        return sink.asFlux()
                .map(data -> ServerSentEvent.builder(data).build())
                .delayElements(Duration.ofSeconds(1));
    }

    // helper to emit
    public void publish(String val) { sink.tryEmitNext(val); }
}
