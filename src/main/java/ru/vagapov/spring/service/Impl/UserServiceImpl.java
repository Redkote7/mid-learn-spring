package ru.vagapov.spring.service.Impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vagapov.spring.dao.UserDao;
import ru.vagapov.spring.dto.User;
import ru.vagapov.spring.entity.UserEntity;
import ru.vagapov.spring.service.UserService;

import java.util.ArrayList;
import java.util.List;

import static ru.vagapov.spring.mappers.UserMapper.toDto;
import static ru.vagapov.spring.mappers.UserMapper.toEntity;

@Service
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    @Transactional
    public void createUser(User user) {
    userDao.createUser(toEntity(user));
    }

    @Override
    @Transactional
    public void updateUser(User user, Long id) {

        userDao.updateUser(toEntity(user), id);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
    userDao.deleteUser(id);
    }

    @Override
    public User findById(Long id) {
        return toDto(userDao.findById(id));
    }

    @Override
    public User findUserByUserName(String userName) {
        return toDto(userDao.findUserByUserName(userName));
    }

    @Override
    public List<User> findAll() {
        List <UserEntity> userEntityList = userDao.findAll();
        List <User> userList = new ArrayList<>();
        for (UserEntity user:userEntityList) {
            userList.add(toDto(user));
        }
        return userList;
    }

    @Override
    public List<User> findAllUsersByLastName(String lastName) {
        List <UserEntity> userEntityList = userDao.findAllUsersByLastName(lastName);
        List <User> userList = new ArrayList<>();
        for (UserEntity user:userEntityList) {
            userList.add(toDto(user));
        }
        return userList;
    }
}
