package com.genie.springdemo.DepedencyInjection;
import com.genie.springdemo.LooseCoupling.IEngine;
public class Car {

    private IEngine engine;

    //Using Setter :Implement the dependencies
    public void setEngine(IEngine engine) {
        this.engine = engine;
    }


    //Using Constructor : Implement the dependencies
//    public Car(PetrolEngine engine){
//        this.engine = (IEngine) engine;
//    }


    public void drive(){
        int start = engine.start();

        if (start>=1){
            System.out.println("Engine Started");
        }else{
            System.out.println("Engine in trouble");
        }
    }
}
