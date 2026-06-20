package ru.vagapov.spring.mappers;

import ru.vagapov.spring.entity.UserEntity;
import ru.vagapov.spring.dto.User;

public class UserMapper {

    /**
     * Объект из сущности UserEntity в ДТО User
     * @param userEntity
     * @return User
     */
    public static User toDto(UserEntity userEntity) {
        User user = new User();
        user.setId(userEntity.getId());
        user.setUserName(userEntity.getUserName());
        user.setLastName(userEntity.getLastName());
        user.setEmail(userEntity.getEmail());
        user.setPassword(userEntity.getPassword());
        user.setAge(userEntity.getAge());
        user.setRoles(userEntity.getRoles());
        return user;
    }

    public static UserEntity toEntity(User user) {
        UserEntity userEntity = new UserEntity();
        userEntity.setId(user.getId());
        userEntity.setUserName(user.getUserName());
        userEntity.setLastName(user.getLastName());
        userEntity.setEmail(user.getEmail());
        userEntity.setPassword(user.getPassword());
        userEntity.setAge(user.getAge());
        userEntity.setRoles(user.getRoles());

        return userEntity;
    }
}
