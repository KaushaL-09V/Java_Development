package com.Kaushal.SpringBootP03;

import com.Kaushal.SpringBootP03.Beans.Flipkart;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootP03Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringBootP03Application.class, args);
		Flipkart bean = applicationContext.getBean(Flipkart.class);
		bean.paymentGateWay("10000");

		System.out.println(bean.getUrl());
	}

}
