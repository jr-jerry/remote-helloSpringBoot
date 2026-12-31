package com.ducat.helloSpringBoot.Service;

import com.ducat.helloSpringBoot.DTO.PersonReqDTO;
import com.ducat.helloSpringBoot.DTO.PersonResDTO;
import com.ducat.helloSpringBoot.Model.Person;
import com.ducat.helloSpringBoot.Repo.PersonRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class PersonServiceRealImpl implements PersonService{
    private final PersonRepo personRepo;

    public PersonServiceRealImpl(PersonRepo personRepo) {
        this.personRepo = personRepo;
    }
    @Override
    public ResponseEntity<Map<String, Object>> savePersonInService(PersonReqDTO personReqDTO) {
        Person personEntity=new Person();

        personEntity.setName(personReqDTO.getName());
        personEntity.setPassword(personReqDTO.getPassword());
        personEntity.setIsDeleted(false);

       Person personSavedEntity= personRepo.save(personEntity);

       PersonResDTO personResDTO=new PersonResDTO();
       personResDTO.setName(personSavedEntity.getName());
       personResDTO.setId(personSavedEntity.getId());

       Map<String,Object> responseBody=new HashMap<>();
       responseBody.put("saved person Data ",personResDTO);
        HttpStatus httpStatus=HttpStatus.CREATED;

       ResponseEntity<Map<String, Object>> responseEntity=new ResponseEntity<>(responseBody,httpStatus);
       return responseEntity;
    }

    @Override
    public ResponseEntity<Map<String, Object>> deletePersonInService(Integer personId) {
         //fetch person with given id from db
        Optional<Person> box=personRepo.findById(personId);
        if(box.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Person personEntity=box.get();
        personEntity.setIsDeleted(true);
        personRepo.save(personEntity);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Override
    public ResponseEntity<Map<String, Object>> getPersonById(Integer personId) {
        Optional<Person> box=personRepo.findById(personId) ;
        if(box.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Person fetchPersonEntityFromDB=box.get();
        if(fetchPersonEntityFromDB.getIsDeleted()==true){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        PersonResDTO personResDTO=new PersonResDTO();
        personResDTO.setId(fetchPersonEntityFromDB.getId());
        personResDTO.setName(fetchPersonEntityFromDB.getName());

       return ResponseEntity.ok(Map.of("person data",personResDTO));
    }
}
