package com.emppf;

import com.emppf.dao.*;
import com.emppf.model.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class BackendServicesApplication {


    public static void main(String[] args) {
        SpringApplication.run(BackendServicesApplication.class, args);
    }

}
