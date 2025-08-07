package com.learn.SpringSecDemo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String greet(HttpServletRequest request){
        return "Welcome to my spring security project " +request.getSession().getId(); //here we use getSession().getId() because to get the SessionID. It will get while we login to the page.
    }
}
