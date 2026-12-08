package com.Spring.DependencyInj.Controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Controller1Test {

    @Test
    void testController(){
        Controller1 controller1 = new Controller1();
        System.out.println(controller1.hello());
    }

}