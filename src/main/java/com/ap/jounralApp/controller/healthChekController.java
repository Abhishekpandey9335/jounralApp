package com.ap.jounralApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class healthChekController {

    @GetMapping("/health-check")
    public String healthCheck(){
        return "Ok";
    }

}
