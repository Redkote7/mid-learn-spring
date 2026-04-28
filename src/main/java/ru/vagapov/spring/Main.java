package ru.vagapov.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.vagapov.spring.config.AppConfig;
import ru.vagapov.spring.dto.User;
import ru.vagapov.spring.service.UserService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = ctx.getBean(UserService.class);

        //Здесь можете протестировать создание своих пользователей
        userService.createUser(new User(null, "Ivan", "Ivanov", "ivanov@mail.ru", "12312322", 21));
        userService.createUser(new User(null, "Igor", "Popov", "popov@mail.ru", "889922", 35));
        userService.createUser(new User(null, "Pavel", "Sokolov", "sokolov123@mail.ru", "qwerty", 42));
        userService.createUser(new User(null, "Ignat", "Vorobyev", "vorobyev@mail.ru", "vorobey1", 76));

        List<User> users = userService.findAll();
        for (User user : users) {
            System.out.println(user);
        }

        ctx.close();
    }
}