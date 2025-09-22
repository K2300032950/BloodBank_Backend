package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class BloodDonorApplication extends SpringBootServletInitializer {

    // For WAR deployment
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(BloodDonorApplication.class);
    }

    // For standalone JAR execution
    public static void main(String[] args) {
        SpringApplication.run(BloodDonorApplication.class, args);
    }
}
