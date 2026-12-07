package com.Spring.DependencyInj.Controller;

import org.springframework.stereotype.Controller;

@Controller
public class Controller1 {
    public String hello(){
        System.out.println("*** In Hello method ***");
        return this.getClass().getSimpleName();
    }
}
