package com.Spring.DependencyInj.Controller;

import com.Spring.DependencyInj.Service.GreetingService;
import com.Spring.DependencyInj.Service.GreetingServiceImpl;
import org.springframework.stereotype.Controller;

@Controller
public class Controller1 {

    private final GreetingService greetingService;

    public Controller1() {
        this.greetingService = new GreetingServiceImpl();
    }

    public String hello(){
        System.out.println("*** From Controller method ***");
        return this.getClass().getSimpleName();
    }
}
