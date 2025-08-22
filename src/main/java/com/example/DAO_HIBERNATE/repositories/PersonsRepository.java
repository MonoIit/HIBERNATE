package com.example.DAO_HIBERNATE.repositories;

import com.example.DAO_HIBERNATE.entity.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class PersonsRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public List<Person> getPersonsByCity(String city) {
        List<Person> list = em
                .createQuery("SELECT p FROM Persons p", Person.class)
                .getResultList();

        return list.stream()
                .filter(p -> city.equals(p.getCityOfLiving()))
                .toList();
    }
}
