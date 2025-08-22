package com.example.DAO_HIBERNATE;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("com.example.DAOLayer.entities")
public class DaoHibernateApplication {

	public static void main(String[] args) {
		SpringApplication.run(DaoHibernateApplication.class, args);
	}

}
