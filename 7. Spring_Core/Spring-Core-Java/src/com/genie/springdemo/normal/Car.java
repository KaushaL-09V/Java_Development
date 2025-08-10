package com.genie.springdemo.normal;

/**
 * This class is (Is-a) relationship
 * Extends so is a relationship.
 *
 */
public class Car extends Engine {

    public Car(String model) {
        super(model);
    }

    public void drive(){

        //Start Engine
        //1 method start();
        int start = super.start();
        if (start>=1){
            System.out.println("Engine Started....");
        }
    }
}
