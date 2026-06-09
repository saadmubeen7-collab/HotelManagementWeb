package com.hotelmanagement.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SpringTestController {

    @GetMapping("/test")
    @ResponseBody
    public String test() {

        return "Spring MVC is working!";
    }
}