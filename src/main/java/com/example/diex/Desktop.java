package com.example.diex;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="Computer" , havingValue = "Desktop")
public class Desktop implements Computer {
   public boolean start(){
       System.out.println("Starting Desktop");
       return true;
   }

}
