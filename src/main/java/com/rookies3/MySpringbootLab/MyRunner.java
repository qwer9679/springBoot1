package com.rookies3.MySpringbootLab;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component
public class MyRunner {

    @Value("${myprop.username}")
    private String username;

    @Value("${myprop.port}")
    private int port;

    public String getusername(){
        return username;
    }

    public int getport(){
        return port;
    }
}
