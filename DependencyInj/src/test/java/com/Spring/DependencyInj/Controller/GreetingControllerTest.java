package com.Spring.DependencyInj.Controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
//@ActiveProfiles("EN")
class GreetingControllerTest {

    @Autowired
    private GreetingController greetingController;

    @Test
    void testHello() {
        System.out.println(greetingController.greet());
    }
}