package com.Fita.demoboot12pm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Demoboot12pmApplication {

	public static void main(String[] args) {

         ApplicationContext context = SpringApplication.run(Demoboot12pmApplication.class, args);

         Dev myobj = context.getBean(Dev.class);
         myobj.run();

	}

}
