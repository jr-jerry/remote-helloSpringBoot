package com.ducat.helloSpringBoot.Model;

import jakarta.validation.constraints.NotEmpty;

public class Person {
    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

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
    @NotEmpty(message = "Name should have some value")
    private String name;
}
