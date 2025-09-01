package com.example.DAO_HIBERNATE.repositories;

import com.example.DAO_HIBERNATE.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface PersonsRepository extends JpaRepository<Person, Long> {

    List<Person> findByCityOfLiving(String city);

    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(int age);

    Optional<Person> findByIdNameAndIdSurname(String name, String surname);
}
