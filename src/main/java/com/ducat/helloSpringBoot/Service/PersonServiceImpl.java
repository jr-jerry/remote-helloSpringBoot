package com.ducat.helloSpringBoot.Service;

import com.ducat.helloSpringBoot.Model.Person;
import com.ducat.helloSpringBoot.Repo.PersonRepo;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;


@Service
public class PersonServiceImpl implements PersonService {
    private final PersonRepo personRepo;

    public PersonServiceImpl(PersonRepo personRepo) {
        this.personRepo = personRepo;
    }

    @Override
    public ResponseEntity<Map<String, Object>> deletePersonInService(Integer personId) {
        if(personRepo.deletePersonFromDb(personId)){
            ResponseEntity<Map<String,Object>> responseEntity = new ResponseEntity<>(HttpStatus.NO_CONTENT);
            return responseEntity;
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public ResponseEntity<Map<String,Object>> savePersonInService(Person person) {
        Person savedPerson=personRepo.savePersonToDb(person);

        Map<String,Object> responseBody=new HashMap<>();
        responseBody.put("data saved ",savedPerson);

        HttpStatus statusCode=HttpStatus.CREATED;
        ResponseEntity<Map<String,Object>> responseEntity=new ResponseEntity<>(responseBody,statusCode);
        return responseEntity;
    }
}
