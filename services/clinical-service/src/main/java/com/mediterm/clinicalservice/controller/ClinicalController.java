package com.mediterm.clinicalservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClinicalController {

    @GetMapping("/api/test")
    public String test() {
        return "clinical-service works";
    }
}