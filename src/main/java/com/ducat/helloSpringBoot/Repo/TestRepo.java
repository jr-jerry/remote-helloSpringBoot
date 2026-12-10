package com.ducat.helloSpringBoot.Repo;

import java.util.List;
import java.util.Map;

public interface TestRepo {
    public boolean removeById(Integer id) ;
    public void savePerson(Map<String,Object> map) ;
    public Map<String,Object> updatePersonById(Integer searchId,String updatedName) ;
    public List<Map<String,Object>> findAll();
}
