//package com.ducat.helloSpringBoot.Service;
//
//import com.ducat.helloSpringBoot.DTO.PersonReqDTO;
//import com.ducat.helloSpringBoot.DTO.PersonResDTO;
//import com.ducat.helloSpringBoot.Model.Person;
//import com.ducat.helloSpringBoot.Repo.PersonRepo;
//import lombok.AllArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//
//
//@Service
//public class PersonServiceImpl implements PersonService {
//    private final PersonRepo personRepo;
//
//    public PersonServiceImpl(PersonRepo personRepo) {
//        this.personRepo = personRepo;
//    }
//
//    @Override
//    public ResponseEntity<Map<String, Object>> getPersonById(Integer personId) {
//        /**
//         * personService-->personRepo(Fetch person with given id from db) return response Person Entity (Wrap inside ResponseEntity and return )
//         */
//        Optional<Person> box= personRepo.getPersonFromDb(personId);
//        if(box.isEmpty()){
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//        Person person = box.get();
//        PersonResDTO personResDTO = convertToPersonResDTO(person);
//        HttpStatus httpStatus = HttpStatus.OK;
//
//        Map<String,Object> responseBody=new HashMap<>();
//        responseBody.put("person data",personResDTO);
//        return new ResponseEntity<>(responseBody, httpStatus);
//    }
//
//    @Override
//    public ResponseEntity<Map<String, Object>> deletePersonInService(Integer personId) {
//        if(personRepo.deletePersonFromDb(personId)){
//            ResponseEntity<Map<String,Object>> responseEntity = new ResponseEntity<>(HttpStatus.NO_CONTENT);
//            return responseEntity;
//        }else{
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }
//
//    @Override
//    public ResponseEntity<Map<String,Object>> savePersonInService(PersonReqDTO personReqDTO) {
//
//        Person filledPersonObj=convertToPerson(personReqDTO);
//        Person savedPerson=personRepo.savePersonToDb(filledPersonObj);
//
//        PersonResDTO personResDTO = convertToPersonResDTO(savedPerson);
//
//        Map<String,Object> responseBody=new HashMap<>();
//        responseBody.put("data saved ",personResDTO);
//
//        HttpStatus statusCode=HttpStatus.CREATED;
//        ResponseEntity<Map<String,Object>> responseEntity=new ResponseEntity<>(responseBody,statusCode);
//        return responseEntity;
//    }
//
//    public static Person convertToPerson(PersonReqDTO personReqDTO){
//        Person emptyPerson=new Person();
//
//        emptyPerson.setId(personReqDTO.getId());
//        emptyPerson.setName(personReqDTO.getName());
//        emptyPerson.setPassword(personReqDTO.getPassword());
//        emptyPerson.setIsDeleted(false);
//
//        return emptyPerson;
//    }
//    public static PersonResDTO convertToPersonResDTO(Person person){
//        PersonResDTO emptypersonResDTO=new PersonResDTO();
//        emptypersonResDTO.setId(person.getId());
//        emptypersonResDTO.setName(person.getName());
//        return emptypersonResDTO;
//    }
//}
