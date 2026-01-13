package com.teay.greetings;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    private final GreetingService greetingService;

    public Hello(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping(value = "/greet")
    public String greet (@RequestParam(defaultValue = "World") String name){
        return greetingService.processGreeting(name);
    }
}
