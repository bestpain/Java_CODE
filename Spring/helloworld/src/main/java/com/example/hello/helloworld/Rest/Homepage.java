package com.example.hello.helloworld.Rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Homepage {
    @GetMapping("/")
    public String SayHello() {
        return "d world";
    }
}
