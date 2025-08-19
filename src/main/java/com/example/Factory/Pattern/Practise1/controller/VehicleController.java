package com.example.Factory.Pattern.Practise1.controller;

import com.example.Factory.Pattern.Practise1.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @GetMapping("/drive")
    public String vehicle(@RequestParam String type){
        vehicleService.getVehicle(type);
        return "success";
    }
}
