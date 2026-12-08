package com.Spring.DependencyInj.Service;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Primary
@Profile({"TA"})
@Service("Greeting")
public class GreetingServiceImplTamil implements GreetingService{
    @Override
    public String sayHello() {
        return "Base Service-லிருந்து வணக்கம்";
    }
}
