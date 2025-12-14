package com.example.diex;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="Computer" , havingValue = "Laptop")
public class Laptop implements Computer{
    public boolean start(){
        System.out.println("Starting Laptop");
        return true;
    }
}
