package org.example;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
        Car car1 = (Car) context.getBean("car");
        Car car2 = (Car) context.getBean("car");

        System.out.println(car1);
        System.out.println(car2);

    }
}
