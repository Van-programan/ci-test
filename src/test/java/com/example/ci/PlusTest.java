package com.example.ci;

import com.example.ci.service.HelloService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class HelloServiceTest {

    @Autowired
    private HelloService helloService;

    @Test
    void plusShouldReturnSum() {
        int result = helloService.plus(3, 4);
        assertEquals(7, result);
    }
}