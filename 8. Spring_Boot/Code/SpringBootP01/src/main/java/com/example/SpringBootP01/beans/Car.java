package com.example.SpringBootP01.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    @Autowired
    IEngine iEngine;
    public void m1(){
        iEngine.start();
    }
}
