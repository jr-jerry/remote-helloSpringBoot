package com.ducat.helloSpringBoot.Controller;

import com.ducat.helloSpringBoot.Model.Person;
import com.ducat.helloSpringBoot.Service.PersonService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/exception")
    public Map<String,String> getMapping(@PathVariable String id){
        throw new RuntimeException("Kuch exception aay hai person controller me");
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Integer id){
        ResponseEntity<?> responseEntity=personService.deletePersonInService(id);
        return responseEntity;
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String,Object>> add(@Valid  @RequestBody Person person){
        ResponseEntity<Map<String,Object>> responseEntity=personService.savePersonInService(person);
        return responseEntity;
    }
}
