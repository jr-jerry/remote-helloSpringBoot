package com.ducat.helloSpringBoot.Service;

import com.ducat.helloSpringBoot.DTO.PersonReqDTO;
import com.ducat.helloSpringBoot.Model.Person;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface PersonService {
    public ResponseEntity<Map<String,Object>> savePersonInService(PersonReqDTO personReqDTO);
    public ResponseEntity<Map<String,Object>> deletePersonInService(Integer personId);
    public ResponseEntity<Map<String,Object>> getPersonById(Integer personId);
}
