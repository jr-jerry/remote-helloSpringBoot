package com.ducat.helloSpringBoot.Repo;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class TestRepoImpl implements TestRepo {
    private List<Map<String,Object>> temporaryList;
    public TestRepoImpl( ){
        this.temporaryList = new ArrayList<>();
    }

    public boolean removeById(Integer id){
        for(Map<String,Object> map:temporaryList){
            if(map.get("id").equals(id)){
                temporaryList.remove(map);
                return true;
            }
        }
        return false;
    }
    public void savePerson(Map<String,Object> map){
        temporaryList.add(map);
    }
    public Map<String,Object> updatePersonById(Integer searchId,String updatedName){
        for(Map<String,Object> map:temporaryList){
            if(map.get("id").equals(searchId)){
                map.put("username",updatedName);
                Map<String,Object> updatedMap= map;
                return updatedMap;
            }
        }
        return Map.of("message","No id found ");
    }
    public List<Map<String,Object>> findAll(){
        return temporaryList;
    }

}
