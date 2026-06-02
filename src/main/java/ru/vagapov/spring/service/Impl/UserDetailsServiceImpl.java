package ru.vagapov.spring.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.vagapov.spring.dao.UserDao;
import ru.vagapov.spring.entity.UserEntity;
import ru.vagapov.spring.service.UserService;

import java.util.Objects;

/**
 * Класс UserDetailsServiceImpl - это реализация интерфейса UserDetailsService, который предоставляет механизм для загрузки информации о пользователе из базы данных.
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

        private final UserDao userDao;

    @Autowired
    public UserDetailsServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    /**
     * Метод, который возвращает экземпляр интерфейса UserDetails, предоставляющий информации о пользователе, необходимую для авторизации.
     *
     * @param username the username identifying the user whose data is required.
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserDetails user = userDao.findUserByUserName(username);
        if (Objects.nonNull(user)) {
            return user;
        } else {
            throw new UsernameNotFoundException("Пользователь не найден");
        }
    }
}
