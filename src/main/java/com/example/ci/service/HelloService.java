package com.example.ci.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public int plus(int a, int b){
        return a+b;
    }
}
