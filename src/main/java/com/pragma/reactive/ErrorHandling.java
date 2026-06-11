package com.pragma.reactive;

import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class EventHandler {
    public Flux<String> handleEvents() {
        return Flux.just("Event 1", "Event 2", "Event 3");
    }
}