package com.example.hms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
Create the Project
- create Spring Boot project
- add required dependencies
- configure MySQL in application.properties
*/
@SpringBootApplication
public class HospitalManagementApplication {

    // Starts the Spring Boot application
    public static void main(String[] args) {
        SpringApplication.run(HospitalManagementApplication.class, args);
    }
}
