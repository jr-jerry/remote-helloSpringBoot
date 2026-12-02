package com.ducat.helloSpringBoot;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class TestService {
    public boolean logicTest(Map<String,Object> map){
        int age=(int)map.get("age");

        if(age>18){
            return true;
        }else{
            return false;
        }
    }
}
