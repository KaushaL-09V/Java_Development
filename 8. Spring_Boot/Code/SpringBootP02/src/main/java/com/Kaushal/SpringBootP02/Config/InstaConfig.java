package com.Kaushal.SpringBootP02.Config;

import com.Kaushal.SpringBootP02.Bean.Reels;
import org.springframework.cglib.core.Local;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class InstaConfig {

    @Bean
    public LocalDateTime getInstance(){
        return LocalDateTime.now();
    }
}
