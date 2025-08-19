package com.example.Factory.Pattern.Practise1.model;

import com.example.Factory.Pattern.Practise1.Vehicle;
import org.springframework.stereotype.Component;

@Component("bike")
public class Bike implements Vehicle {

    @Override
    public void drive() {
        System.out.println("Lets ride a bike");
    }
}
