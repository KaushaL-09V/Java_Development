package com.Kaushal.SpringBootP02;

import com.Kaushal.SpringBootP02.Bean.Instagram;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootP02Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringBootP02Application.class, args);
		Instagram bean = applicationContext.getBean(Instagram.class);
		bean.play();

	}
}
