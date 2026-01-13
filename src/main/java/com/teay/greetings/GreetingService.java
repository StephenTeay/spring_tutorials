package com.teay.greetings;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {
    private final VisitorRepository visitorRepository;

    public GreetingService(VisitorRepository visitorRepository){
        this.visitorRepository =visitorRepository;
    }

    public String processGreeting(String name){
        if(name.equalsIgnoreCase("Sunday")){
            return "This guy is not serious";
        }
        visitorRepository.save(new Visitor(name));
        return "Hello, "+name+" welcome on board";
    }
}
