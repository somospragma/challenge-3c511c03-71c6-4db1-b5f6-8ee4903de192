package com.pragma.reactive;

import org.springframework.stereotype.Service;

@Service
public class FallbackService {
    public String fallbackMethod() {
        return "Fallback response";
    }
}