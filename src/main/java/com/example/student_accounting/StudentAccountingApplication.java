package com.example.student_accounting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan
public class StudentAccountingApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentAccountingApplication.class, args);
	}

}
