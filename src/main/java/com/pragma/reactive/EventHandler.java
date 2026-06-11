package com.pragma.reactive;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class ReactiveController {
    private final EventHandler eventHandler;
    private final ErrorHandling errorHandling;

    public ReactiveController(EventHandler eventHandler, ErrorHandling errorHandling) {
        this.eventHandler = eventHandler;
        this.errorHandling = errorHandling;
    }

    @PostMapping(value = "/events", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<String> processEvent(@RequestBody String event) {
        return errorHandling.handleError(Mono.just(event));
    }
}