package com.Kaushal.SpringBootP03.Beans;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class PaytmPay implements Partners{

    public PaytmPay() {
        System.out.println("PaytmPay  Constructor....");
    }

    @Override
    public void payment(String amount) {
        System.out.println("PaytmPay Payment done for: "+amount);
    }
}
