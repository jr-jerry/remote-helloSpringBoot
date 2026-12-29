package com.ducat.helloSpringBoot.Repo;

import com.ducat.helloSpringBoot.Model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonRepo extends JpaRepository<Person,Integer> {
}
