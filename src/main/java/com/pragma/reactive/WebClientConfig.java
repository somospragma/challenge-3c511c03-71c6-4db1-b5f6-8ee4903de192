package com.pragma.reactive;

import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class ErrorHandling {
    public Mono<String> handleError(Mono<String> source) {
        return source.onErrorResume(throwable -> Mono.just("Error occurred: " + throwable.getMessage()))
                     .onErrorMap(throwable -> new RuntimeException("Mapped error: " + throwable.getMessage()));
    }
}