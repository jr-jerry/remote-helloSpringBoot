package com.ducat.helloSpringBoot.Controller;

import com.ducat.helloSpringBoot.Model.Person;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class PersonController {
    @GetMapping("/user/{id}")
    public Map<String,String> getMapping(@PathVariable String id){
        throw new RuntimeException("Kuch exception aay hai person controller me");
//        return Map.of("id",id);
    }
    @PostMapping("/add")
    public String add(@Valid  @RequestBody Person person){
        System.out.println("Data received -->"+person);
        return person.toString();
    }
}
