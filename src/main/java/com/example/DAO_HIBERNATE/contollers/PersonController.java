package com.example.DAO_HIBERNATE.contollers;

import com.example.DAO_HIBERNATE.entity.Person;
import com.example.DAO_HIBERNATE.repositories.PersonsRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonsRepository personsRepository;

    public PersonController(PersonsRepository personsRepository) {
        this.personsRepository = personsRepository;
    }


    @GetMapping
    public List<Person> getAllPersons() {
        return personsRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Person> getPerson(@PathVariable Long id) {
        return personsRepository.findById(id);
    }

    @PostMapping
    public Person createPerson(@RequestBody Person person) {
        return personsRepository.save(person);
    }

    @PutMapping("/{id}")
    public Person updatePerson(@PathVariable Long id, @RequestBody Person updatedPerson) {
        return personsRepository.findById(id)
                .map(person -> {
                    person.setName(updatedPerson.getName());
                    person.setSurname(updatedPerson.getSurname());
                    person.setAge(updatedPerson.getAge());
                    person.setCityOfLiving(updatedPerson.getCityOfLiving());
                    return personsRepository.save(person);
                })
                .orElseThrow(() -> new RuntimeException("Person not found"));
    }

    @DeleteMapping("/{id}")
    public void deletePerson(@PathVariable Long id) {
        personsRepository.deleteById(id);
    }

    @GetMapping("/city/{city}")
    public List<Person> getByCity(@PathVariable String city) {
        return personsRepository.findByCityOfLiving(city);
    }

    @GetMapping("/younger/{age}")
    public List<Person> getByAgeLessThan(@PathVariable int age) {
        return personsRepository.findByIdAgeLessThanOrderByIdAgeAsc(age);
    }

    @GetMapping("/search")
    public Optional<Person> getByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname
    ) {
        return personsRepository.findByIdNameAndIdSurname(name, surname);
    }
}

