package com.Spring.DependencyInj.Service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("EN")
@Service("Greeting")
public class GreetingServiceImpl implements GreetingService{
    @Override
    public String sayHello() {
        return "Hello From Base Service";
    }
}
