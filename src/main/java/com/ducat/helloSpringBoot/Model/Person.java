package com.ducat.helloSpringBoot.Model;

import jakarta.validation.constraints.*;

public class Person {
    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
    @Min(value = 0,message = "Your id should be above 0")
    @Max(value = 100,message = "Your id not more then 100")
    private Integer id;
    public Person(){

    }
    public Person(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    @NotBlank(message = "Name should have some value")
    @Size(min = 4,max = 6,message = "Your name should be min 4 length and max 6")
    private String name;
}
