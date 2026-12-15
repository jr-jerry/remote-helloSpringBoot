package com.ducat.helloSpringBoot.Exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalLevelExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public String handleException(Exception e){
        System.out.println("Exception caught in handleException of global class method");
        return e.getMessage();
    }
}
