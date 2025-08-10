package org.example;

public class Car {

    IEngine engine;

//    public void setEngine(IEngine engine) {
//        this.engine = engine;
//    }


    public Car(IEngine engine) {
        this.engine = engine;
    }

    public void drive(){
        int start = engine.start();

        if (start==1){
            System.out.println("Car Driving....");
        }else{
            System.out.println("Car is not Driving....");
        }
    }
}
