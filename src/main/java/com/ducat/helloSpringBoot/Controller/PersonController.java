package com.ducat.helloSpringBoot.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class PersonController {
    @GetMapping("/user/{id}")
    public Map<String,String> getMapping(@PathVariable String id){
        throw new RuntimeException("Kuch exception aay hai person controller me");
//        return Map.of("id",id);
    }
}
