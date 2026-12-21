package com.ducat.helloSpringBoot.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalLevelExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public String handleException(Exception e){
        System.out.println("Exception caught in handleException of global class method");
        return e.getMessage();
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        Map<String,String> errorMap = new HashMap<>();

        List<FieldError> fieldErrorList= e.getBindingResult().getFieldErrors() ;
        System.out.println("errorList:"+fieldErrorList);

        for(FieldError fieldError:fieldErrorList)
            errorMap.put(fieldError.getField(),fieldError.getDefaultMessage());

        return new ResponseEntity<>(errorMap, HttpStatus.BAD_REQUEST);
    }
}
