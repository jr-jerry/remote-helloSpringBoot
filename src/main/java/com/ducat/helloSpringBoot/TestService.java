package com.ducat.helloSpringBoot;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class TestService {
     private final TestRepo testRepo;
     public TestService(TestRepo testRepo) {
         this.testRepo = testRepo;
     }
    public boolean deletePersonById(Integer id){
       return testRepo.removeById(id);
    }

    public boolean logicTest(Map<String,Object> map){
        int age=(int)map.get("age");

        if(age>18){
            testRepo.savePerson(map);
            return true;
        }else{
            return false;
        }
    }
    public Map<String,Object> updateData(Integer id,String name){
        Integer searchId=id;
        String updatedName=name;

        for(Map<String,Object> map:temporaryList){
            if(map.get("id").equals(searchId)){
                map.put("username",updatedName);
                Map<String,Object> updatedMap= map;
                return updatedMap;
            }
        }
        return Map.of("message","No id found ");
    }
    public List<Map<String,Object>> readAll(){
        return temporaryList;
    }
}
