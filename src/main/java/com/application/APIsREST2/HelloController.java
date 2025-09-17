package com.application.APIsREST2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Bienvenue dans mon API Spring Boot 🚀";
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World depuis Spring Boot !";
    }
}
