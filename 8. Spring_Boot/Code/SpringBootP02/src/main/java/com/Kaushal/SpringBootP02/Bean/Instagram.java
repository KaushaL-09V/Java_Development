package com.Kaushal.SpringBootP02.Bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class Instagram {

    @Autowired
    Reels reels;

    @Autowired
    LocalDateTime localDateTime;

    public void play(){

        System.out.println("Login at: "+localDateTime);
        reels.dance();
    }
}
