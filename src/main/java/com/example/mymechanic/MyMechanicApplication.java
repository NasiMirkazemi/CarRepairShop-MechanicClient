package com.example.mymechanic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class MyMechanicApplication {

    public static void main(String[] args) {

        SpringApplication.run(MyMechanicApplication.class, args);
    }

}
