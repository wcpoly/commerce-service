package com.macaron.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // 這個就叫做一個API
    @GetMapping("/hello")
    public String hello (){
        return "Hello, World";
    }

    @GetMapping("/hii")
    public String hii () {
        return "Hi, 1233333";
    }


    @PostMapping("/post")
    public String post () {
        return "Postttttt";
    }

    @PutMapping("/put")
    public String put(){
        return "Put";
    }
}
