package com.example.DAO_HIBERNATE.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Embeddable
public class PersonId implements Serializable {
    private String name;
    private String surname;
    private Integer age;
}
