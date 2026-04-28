package ru.vagapov.spring.dao;

import ru.vagapov.spring.dto.User;
import ru.vagapov.spring.entity.UserEntity;

import java.util.List;

/**
 * Интерфейс UserDao (ДАО) предназначен для работы с базой данных
 */
public interface UserDao {

    void createUser(UserEntity userEntity);

    void updateUser(UserEntity userEntity, Long id);

    void deleteUser(Long id);

    UserEntity findById(Long id);

    UserEntity findUserByUserName(String userName);

    List<UserEntity> findAll();

    List<UserEntity> findAllUsersByLastName(String lastName);

}
