package com.example.diex;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DiexApplication  implements CommandLineRunner {
	@Autowired
	Programmer p1;

	public static void main(String[] args)
	{
		SpringApplication.run(DiexApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		p1.getProgrammer();
	}
}
