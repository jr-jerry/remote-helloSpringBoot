package com.ducat.helloSpringBoot.Service;

import com.ducat.helloSpringBoot.Exception.InvalidIdException;
import com.ducat.helloSpringBoot.Repo.TestRepo;
import com.ducat.helloSpringBoot.Repo.TestRepoImpl;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TestServiceImpl implements TestService {
     private final TestRepo testRepoImpl;
     public TestServiceImpl(TestRepo testRepoImpl) {
         this.testRepoImpl = testRepoImpl;
     }

    public boolean deletePersonById(Integer id) {
         if(id<0){
             throw new InvalidIdException("Id can't be less than 0");
         }
        return testRepoImpl.removeById(id);
    }

    public boolean logicTest(Map<String,Object> map){
        int age=(int)map.get("age");

        if(age>18){
            testRepoImpl.savePerson(map);
            return true;
        }else{
            return false;
        }
    }
    public Map<String,Object> updateData(Integer id,String name){
         return testRepoImpl.updatePersonById(id,name);
    }
    public List<Map<String,Object>> readAll(){
       return testRepoImpl.findAll();
    }
}
