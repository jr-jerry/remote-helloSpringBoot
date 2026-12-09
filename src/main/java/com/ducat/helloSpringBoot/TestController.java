package com.ducat.helloSpringBoot;

import lombok.Getter;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class TestController {
    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }
    @GetMapping("/message")
    public String getEndpoint1(){
        return "Hello World";
    }

    @PostMapping("/signUp")
    public String signUp(@RequestBody Map<String,Object> map){

        System.out.println("Data received -->"+map);
        boolean dataValid=testService.logicTest(map);

        return "Data received data valid"+dataValid;
    }

    @GetMapping("/all")
    public List<Map<String,Object>> getAll(){
       List<Map<String,Object>> temporaryList= testService.readAll();
       return temporaryList;
    }
    @DeleteMapping("/delete")
    public String deleteEndpoint(@RequestBody Map<String,Object> map){

        boolean isDeleted=testService.deletePersonById((Integer)map.get("id") );
        if(isDeleted){
            return "Deleted Successfully";
        }else{
            return "Delete Failed";
        }
    }

    @PutMapping("/update")
    public String updateEndpoint(@RequestBody Map<String,Object> map){
        Integer id=(Integer)map.get("id");
        String name=map.get("username").toString();

        Map<String,Object> responseMap=testService.updateData(id,name);
        return responseMap.toString();
    }
}
