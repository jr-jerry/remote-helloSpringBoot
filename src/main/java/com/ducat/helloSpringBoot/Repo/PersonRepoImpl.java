package com.ducat.helloSpringBoot.Repo;

import com.ducat.helloSpringBoot.Model.Person;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PersonRepoImpl implements PersonRepo {
    private final List<Person> temporaryDb;

    public PersonRepoImpl( ) {
        this.temporaryDb = new ArrayList<>();
    }

    @Override
    public Person savePersonToDb(Person person) {
        /**
         * save(Entity)-->return savedEntity
         * Person savedPersonRef=personRepo.save(person);
         * return savedPersonRef;
         */
      temporaryDb.add(person);
      return person;
    }
}
