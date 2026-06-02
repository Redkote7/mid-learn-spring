package ru.vagapov.spring.dao.Impl;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.vagapov.spring.dao.UserDao;
import ru.vagapov.spring.entity.UserEntity;
import ru.vagapov.spring.mappers.UserMapper;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static ru.vagapov.spring.mappers.UserMapper.toDto;

@Repository
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void createUser(UserEntity userEntity) {
        entityManager.persist(userEntity);
    }

    @Override
    public void updateUser(UserEntity userEntity, Long id) {
        UserEntity userUpdate = entityManager.find(UserEntity.class, id);
        userUpdate.setUserName(userEntity.getUserName());
        userUpdate.setLastName(userEntity.getLastName());
        userUpdate.setEmail(userEntity.getEmail());
        userUpdate.setPassword(userEntity.getPassword());
        userUpdate.setAge(userEntity.getAge());
    }

    @Override
    public void deleteUser(Long id) {
        UserEntity userDelete = entityManager.find(UserEntity.class, id);
        entityManager.remove(userDelete);
    }

    @Override
    public UserEntity findById(Long id) {
        UserEntity userEntity = entityManager.find(UserEntity.class, id);
        return userEntity;
    }

    @Override
    @Transactional
    public UserEntity findUserByUserName(String userName) {
         List <UserEntity> userEntityList= entityManager.createQuery("SELECT u FROM UserEntity u WHERE u.userName = :userName", UserEntity.class).setParameter("userName", userName).getResultList();

        if (!userEntityList.isEmpty()) {
            UserEntity userEntity = userEntityList.get(0);

         return userEntity;} else { return null;}
    }

    @Override
    public List<UserEntity> findAll() {
        return entityManager.createQuery("SELECT u FROM UserEntity u", UserEntity.class).getResultList();
    }

    @Override
    public List<UserEntity> findAllUsersByLastName(String lastName) {
        return entityManager.createQuery("SELECT u FROM UserEntity u WHERE u.lastName = :lastName", UserEntity.class).setParameter("lastName", lastName).getResultList();
    }

}
