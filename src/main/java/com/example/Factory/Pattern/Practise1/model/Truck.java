package com.example.Factory.Pattern.Practise1.model;

import com.example.Factory.Pattern.Practise1.Vehicle;
import org.springframework.stereotype.Component;

@Component("truck")
public class Truck implements Vehicle {

    @Override
    public void drive() {
        System.out.println("Lets drive a truck..");
    }
}
