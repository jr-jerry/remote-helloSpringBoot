package com.ducat.helloSpringBoot.Repo;

import com.ducat.helloSpringBoot.Model.Person;

public interface PersonRepo {
    public Person savePersonToDb(Person person);
}
