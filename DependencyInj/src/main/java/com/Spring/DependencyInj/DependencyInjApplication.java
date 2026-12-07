package com.Spring.DependencyInj;

import com.Spring.DependencyInj.Controller.Controller1;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DependencyInjApplication {

	public static void main(String[] args) {
	ApplicationContext ac =
			SpringApplication.run(DependencyInjApplication.class, args);

		Controller1 c1 = ac.getBean(Controller1.class);

		System.out.println("In Main Method");

		System.out.println(c1.hello());
	}

}
