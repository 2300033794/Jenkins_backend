package com.klef.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VController {
    
    @GetMapping("/")
    public String hello() {
        return "hai jenkins";
    }
    
    
    @GetMapping("/test")
    public String test() {
        return "test endpoint for jenkins";
    }
}