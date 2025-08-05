package com.dcl.spring.DI;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext ac=new AnnotationConfigApplicationContext(AppConfig.class);
        Car car=ac.getBean(Car.class);
        System.out.println(car);
        System.out.println(car.getEngine());
    }
}
