package com.Spring.DependencyInj.Controller;

import com.Spring.DependencyInj.Service.GreetingService;
import org.springframework.stereotype.Controller;

@Controller
public class GreetingController {
    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public String greet(){
        return greetingService.sayHello();
    }
}
