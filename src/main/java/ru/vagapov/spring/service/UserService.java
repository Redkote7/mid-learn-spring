package ru.vagapov.spring.service;

import ru.vagapov.spring.dto.User;
import ru.vagapov.spring.entity.UserEntity;

import java.util.List;

/**
 * Интерфейс UserService (Сервис) отвечает за бизнес-логику
 */
public interface UserService {
    /**
     * Создание пользователя
     * @param user
     */
    void createUser(User user);

    /**
     * Обновление пользователя
     * @param user данные пользователя
     * @param id идентификатор пользователя
     */
    void updateUser(User user, Long id);

    void deleteUser(Long id);

    /**
     * Поиск пользователя по ID
     * @param id идентификатор пользователя
     * @return данные пользователя
     */
    User findById(Long id);

    User findUserByUserName(String userName);

    List<User> findAll();

    List<User> findAllUsersByLastName(String lastName);

}
