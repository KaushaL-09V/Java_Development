package com.genie.springdemo.normal;


/**
 * this class is (Has A) relationship.
 * we create a new object of particular class so its has a relationship.
 */
public class Car2 {

    void drive(){

        //Has-A relationship
        Engine engine = new Engine("2023");
        int start = engine.start();

        if (start>=1){
            System.out.println("Engine is Starting.......");
        }
    }
}
