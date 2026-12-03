package com.ducat.helloSpringBoot;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class TestService {
    private List<Map<String,Object>> temporaryList;
    public TestService(){
        temporaryList = new ArrayList<>();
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

    public boolean logicTest(Map<String,Object> map){
        int age=(int)map.get("age");

        if(age>18){
            temporaryList.add(map);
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
