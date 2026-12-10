package com.ducat.helloSpringBoot.Service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TestServiceImpl_2 implements TestService{
    @Override
    public boolean deletePersonById(Integer id) {
        return false;
    }
    @Override
    public boolean logicTest(Map<String, Object> map) {
        System.out.println("Implementation 2 used ");
        return false;
    }
    @Override
    public Map<String, Object> updateData(Integer id, String name) {
        return Map.of();
    }
    @Override
    public List<Map<String, Object>> readAll() {
        return List.of();
    }
}
