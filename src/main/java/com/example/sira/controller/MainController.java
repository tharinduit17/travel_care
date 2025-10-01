package com.example.sira.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @RequestMapping(value = "/service-checks/insurance", method = RequestMethod.GET)
    public String serviceChecks() {
        return "Service Checks";
    }


}
