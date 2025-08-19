package com.example.Factory.Pattern.Practise1.model;

import com.example.Factory.Pattern.Practise1.Vehicle;
import org.springframework.stereotype.Component;

@Component("car")
public class Car implements Vehicle {

    @Override
    public void drive() {
        System.out.println("Lets drive a car..");
    }
}
