package com.codex.jenkinshello.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String getHelloMessage() {
        return "Hello Jenkins";
    }
}
