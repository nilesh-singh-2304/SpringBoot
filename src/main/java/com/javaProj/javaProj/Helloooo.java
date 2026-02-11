package com.javaProj.javaProj;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Helloooo {

    @GetMapping("/")
    public String Hello(){
        return "Hello World";
    }
}
