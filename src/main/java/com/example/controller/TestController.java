package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")

public class TestController {
    @GetMapping("a")
    public String sayHello(){
        return "<center><h1>Anuvab has been placed at Accenture!!!</h1></center>";
    }
    @GetMapping("s")
    public String sayHello2(){
        return "<center><h1>Shruti has been placed at Infosys!!!</h1></center>";
    }

}
