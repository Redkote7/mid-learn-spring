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

    /**
     * Удаление пользователя по ID
     * @param id
     */
    void deleteUser(Long id);

    /**
     * Поиск пользователя по ID
     * @param id идентификатор пользователя
     * @return User - данные пользователя
     */
    User findById(Long id);

    /**
     * Поиск пользователя по userName
     * @param userName
     * @return User - данные пользователя
     */
    User findUserByUserName(String userName);

    /**
     * Метод возвращающий список всех пользователей
     * @return List User
     */
    List<User> findAll();

    /**
     * Метод возвращающий список всех пользователей с одинаковой фамилии
     * @param lastName
     * @return List User
     */
    List<User> findAllUsersByLastName(String lastName);

    /**
     * Поиск пользователя по имени, возвращающий сущность UserEntity (без слоя DTO - User)
     * Для связи с BookEntity
     * @param UserName
     * @return UserEntity
     */
    UserEntity findUserEntityByUserName(String UserName);



}
