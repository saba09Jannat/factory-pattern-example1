package com.example.Factory.Pattern.Practise1.service;

import com.example.Factory.Pattern.Practise1.Vehicle;
import com.example.Factory.Pattern.Practise1.VehicleFactory;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    private VehicleFactory vehicleFactory;

    public VehicleService(VehicleFactory vehicleFactory){
        this.vehicleFactory=vehicleFactory;
    }

    public void getVehicle (String type){
        Vehicle v = vehicleFactory.getVehichleObject(type);
        v.drive();
    }
}
