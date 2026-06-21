package ru.vagapov.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import ru.vagapov.spring.service.Impl.UserApiService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootSecurityApplication implements CommandLineRunner {

    @Autowired
    UserApiService userApiService;

    public static void main(String[] args) {
        SpringApplication.run(SpringBootSecurityApplication.class, args);


    }
    @Override
    public void run(String... args) throws Exception {
        userApiService.containMethod();
    }
}