package com.ducat.helloSpringBoot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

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
}
