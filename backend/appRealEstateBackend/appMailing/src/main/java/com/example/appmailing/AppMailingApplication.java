package com.example.appmailing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
@ComponentScan({"Controllers","Services","Security"})
@Configuration
public class AppMailingApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppMailingApplication.class, args);
    }

}
