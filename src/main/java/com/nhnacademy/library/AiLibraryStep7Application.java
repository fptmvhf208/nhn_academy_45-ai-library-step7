package com.nhnacademy.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@EnableCaching
public class AiLibraryStep7Application {

    public static void main(String[] args) {
        SpringApplication.run(AiLibraryStep7Application.class, args);
    }
}