package com.ducat.helloSpringBoot.Repo;

import com.ducat.helloSpringBoot.Model.Person;

import java.util.Optional;

public interface PersonRepo {
    public Person savePersonToDb(Person person);
    public Boolean deletePersonFromDb(Integer personId);
    public Optional<Person> getPersonFromDb(Integer personId);
}
