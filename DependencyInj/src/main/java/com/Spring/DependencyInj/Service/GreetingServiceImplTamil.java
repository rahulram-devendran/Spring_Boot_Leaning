package com.Spring.DependencyInj.Service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile({"தமிழ்","default"})
@Service("Greeting")
public class GreetingServiceImplTamil implements GreetingService{
    @Override
    public String sayHello() {
        return "வணக்கம்";
    }
}
