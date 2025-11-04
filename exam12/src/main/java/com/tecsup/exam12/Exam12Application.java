package com.tecsup.exam12;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class Exam12Application {

    public static void main(String[] args) {
        SpringApplication.run(Exam12Application.class, args);
    }

}
