package com.example.DAO_HIBERNATE.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Person {

    @EmbeddedId
    private PersonId id;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "city_of_living")
    private String cityOfLiving;

    public String getName() { return id.getName(); }
    public void setName(String name) { id.setName(name); }

    public String getSurname() { return id.getSurname(); }
    public void setSurname(String surname) { id.setSurname(surname); }

    public Integer getAge() { return id.getAge(); }
    public void setAge(Integer age) { id.setAge(age); }
}
