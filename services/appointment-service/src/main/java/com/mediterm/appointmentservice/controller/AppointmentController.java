package com.mediterm.appointmentservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppointmentController {

    @GetMapping("/api/test")
    public String test() {
        return "appointment-service works";
    }
}