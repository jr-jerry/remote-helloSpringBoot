package com.ducat.helloSpringBoot.Repo;

import com.ducat.helloSpringBoot.Model.Person;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Repository
public class PersonRepoImpl implements PersonRepo {
    private final List<Person> temporaryDb;

    public PersonRepoImpl( ) {
        this.temporaryDb = new ArrayList<>();
    }

    @Override
    public Boolean deletePersonFromDb(Integer personId) {
      /** Why not this
       *  for(int idx=0;idx<temporaryDb.size();idx++){
            if(temporaryDb.get(idx).getId().equals(personId)){
                temporaryDb.remove(idx);
            }
        }
       */
        Iterator<Person> iterator = temporaryDb.iterator();
        while (iterator.hasNext()) {
            Person person = iterator.next();
            if (person.getId().equals(personId)) {
                iterator.remove();
                return true;
            }
        }
        return false;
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
