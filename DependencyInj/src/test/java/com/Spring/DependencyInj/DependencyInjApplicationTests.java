package com.Spring.DependencyInj;

import com.Spring.DependencyInj.Controller.Controller1;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class DependencyInjApplicationTests {

	@Autowired
	Controller1 controller1;

	@Autowired
	ApplicationContext applicationContext;

	@Test
	@Disabled
	void testApplicationContect(){
		Controller1 c1 = applicationContext.getBean(Controller1.class);

		System.out.println(c1.hello());
	}

	@Test
	void testController(){
		System.out.println(controller1.hello());
	}

	@Test
	void contextLoads() {
	}

}
