package com.tsosm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TsosmApplication {

    public static void main(String[] args) {
        SpringApplication.run(TsosmApplication.class, args);
    }
}
