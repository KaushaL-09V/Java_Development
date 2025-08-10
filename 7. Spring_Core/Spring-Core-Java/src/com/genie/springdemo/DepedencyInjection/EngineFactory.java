package com.genie.springdemo.DepedencyInjection;

import com.genie.springdemo.LooseCoupling.DieselEngine;
import com.genie.springdemo.LooseCoupling.IEngine;
import com.genie.springdemo.LooseCoupling.PetrolEngine;

public class EngineFactory {

    public IEngine getInstance(String engineName){

        if (engineName.equals("Petrol")){
            return new PetrolEngine();
        }else {
            return new DieselEngine();
        }
    }
}
