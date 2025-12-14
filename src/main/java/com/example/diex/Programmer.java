package com.example.diex;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Programmer {
    @Autowired
    Computer comp ;

    void getProgrammer(){
        comp.start();
    }


}
