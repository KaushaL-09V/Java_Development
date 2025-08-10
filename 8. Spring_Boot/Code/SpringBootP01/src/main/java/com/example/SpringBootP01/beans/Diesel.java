package com.example.SpringBootP01.beans;

import org.springframework.stereotype.Component;

@Component


public class Diesel implements IEngine{

    Diesel(){
        System.out.println("Diesel car started");
    }

    public void start(){
        System.out.println("Diesel Car Started");
    }
}
