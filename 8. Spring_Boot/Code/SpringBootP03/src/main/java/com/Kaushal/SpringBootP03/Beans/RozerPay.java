package com.Kaushal.SpringBootP03.Beans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component

public class RozerPay implements Partners{

    public RozerPay() {
        System.out.println("RozerPay  Constructor....");
    }

    @Override
    public void payment(String amount) {
        System.out.println("RozerPay Payment done for: "+amount);
    }
}
