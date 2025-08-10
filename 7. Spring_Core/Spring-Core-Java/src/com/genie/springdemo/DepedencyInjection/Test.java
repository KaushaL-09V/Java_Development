package com.genie.springdemo.DepedencyInjection;

import com.genie.springdemo.LooseCoupling.IEngine;
import com.genie.springdemo.LooseCoupling.PetrolEngine;

import java.lang.reflect.Field;
import java.security.cert.TrustAnchor;
import java.util.Objects;

public class Test {
    public static void main(String[] args) throws NoSuchFieldException, ClassNotFoundException, InstantiationException, IllegalAccessException {

        Car car = new Car();
//        Car car = new Car(new PetrolEngine());         //Directly calling Constructor method

        car.setEngine(new PetrolEngine());          //Directly Calling Setter method

        car.drive();


        //Reflection API :Use to Access the private field
        //Field dependency injection
//        Class<?> aClass = Class.forName("com.genie.springdemo.DepedencyInjection.Car");
//        Field field = aClass.getDeclaredField("engine");
//        field.setAccessible(true);
//
//        Object instance = aClass.newInstance();
//        Car car = (Car) instance;
//
//        car.setEngine(new PetrolEngine());
//        car.drive();

    }
}
