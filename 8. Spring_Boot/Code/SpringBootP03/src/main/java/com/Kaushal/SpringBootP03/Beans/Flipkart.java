package com.Kaushal.SpringBootP03.Beans;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Flipkart {


    @Autowired
    @Qualifier("jusPay")
    Partners partners;

    @Value("${jdbc.url}")
    private String url;

    public Flipkart() {
        System.out.println("FlipKart Constructor....");
    }

    public String getUrl() {
        return url;
    }

    public void paymentGateWay(String amount){
        partners.payment(amount);
    }
}
