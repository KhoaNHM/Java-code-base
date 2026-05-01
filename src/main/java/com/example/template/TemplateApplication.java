package com.example.template;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TemplateApplication {

    /**
     * Bootstraps the Spring context. After rename, consider renaming this class to match your service.
     *
     * @param args standard Spring Boot arguments
     */
    public static void main(final String[] args) {
        SpringApplication.run(TemplateApplication.class, args);
    }
}
