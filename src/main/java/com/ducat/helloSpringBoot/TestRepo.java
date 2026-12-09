package com.ducat.helloSpringBoot;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class TestRepo {
    private List<Map<String,Object>> temporaryList;
    public TestRepo( ){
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
    public Map<String,Object> updatePersonById(Integer id,String updatedName){

    }

}
