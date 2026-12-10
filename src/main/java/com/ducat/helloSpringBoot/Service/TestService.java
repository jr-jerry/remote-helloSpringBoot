package com.ducat.helloSpringBoot.Service;

import java.util.List;
import java.util.Map;

public interface TestService {
    public boolean deletePersonById(Integer id) ;

    public boolean logicTest(Map<String,Object> map) ;
    public Map<String,Object> updateData(Integer id,String name) ;
    public List<Map<String,Object>> readAll() ;
}
