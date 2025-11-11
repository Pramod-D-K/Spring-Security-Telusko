package com.telusko.spring_security_telusko;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerClass {

    @GetMapping("/")
    public String sayHi(HttpServletRequest request){
        return  "Hello everyone "+ request.getSession().getId();
    }
}
