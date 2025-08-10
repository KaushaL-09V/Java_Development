package com.example.SpringBootP01;

import com.example.SpringBootP01.beans.Car;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootP01Application {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(SpringBootP01Application.class, args);
		 Car bean = applicationContext.getBean(Car.class);

		 bean.m1();
	}

}
