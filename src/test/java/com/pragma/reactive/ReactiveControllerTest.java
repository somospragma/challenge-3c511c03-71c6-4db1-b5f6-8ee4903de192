package com.pragma.reactive;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ResilienceConfig {
    @CircuitBreaker(name = "backend", fallbackMethod = "fallback")
    @Retry(name = "backend")
    @Bulkhead(name = "backend")
    public void resilienceMethods() {
        // Resilience methods
    }

    public void fallback(Throwable t) {
        // Fallback logic
    }
}