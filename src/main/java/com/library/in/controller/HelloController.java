package com.library.in.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/test")
public class HelloController {

    @GetMapping("/health")
    public String testHello() {
        return "Application is Up and Running";
    }
}
