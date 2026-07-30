package com.finance.frauddetection.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fraud-alerts")
public class FraudAlertController {

    @GetMapping("/")
    public String getAll(){
        return "Get All Fraud Alert";
    }

    @GetMapping("/open")
    public String getOpenFraudAlert(){
        return "Get Open Fraud Alert";
    }

    @PutMapping("/{id}/status")
    public String updateFraudAlertStatus(@PathVariable("id") String id, @RequestParam("status") String status){
        return "Update Fraud Alert Status for Id : " + id + " to Status : " + status;
    }


}
