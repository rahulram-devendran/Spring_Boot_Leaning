package com.Spring.DependencyInj.Controller;

import com.Spring.DependencyInj.Service.GreetingService;

public class PropertyInjectedController {
    GreetingService greetingService;

    public String sayWallahi(){
        return greetingService.sayHello()+" from -> "+this.getClass().getSimpleName();
    }
}
