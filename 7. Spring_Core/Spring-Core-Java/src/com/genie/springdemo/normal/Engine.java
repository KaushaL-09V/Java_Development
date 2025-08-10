package com.genie.springdemo.normal;

public class Engine {

    String model;

    public Engine(String model){
        this.model = model;
    }

    public int start(){
        return 1;
    }
}
/*
if we use any approach from above the class then the car class will be become tightly coupled


    --> Always we need to develop our classes with loose coupling .
        --> Loosely Coupling: without creating object and without inheriting properties we should be able to access
         to class method in another class.
 */