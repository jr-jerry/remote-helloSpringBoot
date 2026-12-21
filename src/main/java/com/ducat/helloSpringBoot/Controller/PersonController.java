package com.ducat.helloSpringBoot.Controller;

import com.ducat.helloSpringBoot.Model.Person;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<Map<String,String>> add(@Valid  @RequestBody Person person){
        System.out.println("Data received -->"+person);

        String key="Data";
        String value=person.toString();

        Map<String,String> responseBody=Map.of(key,value);
        HttpStatus statusCode=HttpStatus.CREATED;

        ResponseEntity<Map<String,String>> responseEntity=new ResponseEntity<>(responseBody,statusCode);
        return responseEntity;
    }
}
