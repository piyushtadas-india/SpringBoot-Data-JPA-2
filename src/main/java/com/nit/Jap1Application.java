package com.nit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.nit.entity.Carentity;
import com.nit.repository.CarRepository;

@SpringBootApplication
public class Jap1Application implements CommandLineRunner {

	@Autowired
	CarRepository repo;

	public static void main(String[] args) {
		SpringApplication.run(Jap1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Carentity c = new Carentity();
		c.setCarid(3);
		c.setCarname("Hondai");
		c.setCartype("Honadas");

		repo.save(c);

		System.err.println("Data from DB");

	}
}
