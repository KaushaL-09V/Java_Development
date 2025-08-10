package com.genie.springdemo.LooseCoupling;

public class PetrolEngine implements IEngine{


    @Override
    public int start() {
        System.out.println("Petrol Engine Started");
        return 1;
    }
}
