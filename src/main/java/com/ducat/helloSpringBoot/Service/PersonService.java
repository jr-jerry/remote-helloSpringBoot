package com.ducat.helloSpringBoot.Service;

import com.ducat.helloSpringBoot.Model.Person;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface PersonService {
    public ResponseEntity<Map<String,Object>> savePersonInService(Person person);
    public ResponseEntity<Map<String,Object>> deletePersonInService(Integer personId);
}
