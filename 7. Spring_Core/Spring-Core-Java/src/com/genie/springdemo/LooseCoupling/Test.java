package com.genie.springdemo.LooseCoupling;

public class Test {

    public static void main(String[] args) {

        EngineFactory engineFactory = new EngineFactory();

        Car car = new Car(engineFactory.getInstance("g"));
        car.drive();
    }
}
