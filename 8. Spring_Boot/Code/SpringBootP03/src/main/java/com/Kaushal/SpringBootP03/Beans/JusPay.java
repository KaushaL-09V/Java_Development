package com.Kaushal.SpringBootP03.Beans;


import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class JusPay implements Partners{

    public JusPay() {
        System.out.println("JusPay Constructor....");
    }

    @Override
    public void payment(String amount) {
        System.out.println("JusPay Payment done for: "+amount);
    }
}
