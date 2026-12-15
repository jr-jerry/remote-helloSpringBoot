package com.ducat.helloSpringBoot.Controller;

import com.ducat.helloSpringBoot.Service.TestService;
import com.ducat.helloSpringBoot.Service.TestServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class TestController {
    private final TestService testServiceImpl;

    public TestController(TestService testServiceImpl) {
        this.testServiceImpl = testServiceImpl;
    }
    @GetMapping("/message")
    public String getEndpoint1(){
        return "Hello World";
    }

    @PostMapping("/signUp")
    public String signUp(@RequestBody Map<String,Object> map){

        System.out.println("Data received -->"+map);
        boolean dataValid= testServiceImpl.logicTest(map);

        return "Data received data valid"+dataValid;
    }

    @GetMapping("/all")
    public List<Map<String,Object>> getAll(){
       List<Map<String,Object>> temporaryList= testServiceImpl.readAll();
       return temporaryList;
    }
    @DeleteMapping("/delete")
    public String deleteEndpoint(@RequestBody Map<String,Object> map){

        boolean isDeleted= testServiceImpl.deletePersonById((Integer)map.get("id") );
        if(isDeleted){
            return "Deleted Successfully";
        }else{
            return "Delete Failed";
        }
    }
    @ExceptionHandler(RuntimeException.class)
    public String RuntimeExceptionHandler(RuntimeException e){
        return e.getMessage();
    }
    @PutMapping("/update")
    public String updateEndpoint(@RequestBody Map<String,Object> map){
        Integer id=(Integer)map.get("id");
        String name=map.get("username").toString();

        Map<String,Object> responseMap= testServiceImpl.updateData(id,name);
        return responseMap.toString();
    }
}
