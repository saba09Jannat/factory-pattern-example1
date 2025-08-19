package com.example.Factory.Pattern.Practise1;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class VehicleFactory {

    @Autowired
    private ApplicationContext context;

    public Vehicle getVehichleObject(String vehicleType){
        return (Vehicle) context.getBean(vehicleType);
    }
}
