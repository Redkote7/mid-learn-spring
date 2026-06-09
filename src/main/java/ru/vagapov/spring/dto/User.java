package ru.vagapov.spring.dto;

import ru.vagapov.spring.entity.RoleEntity;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 *Класс ДТО предназначен для связи и передачи данных между классами UserDaoImpl (ДАО) и UserServiceImpl (Сервисом)
 */
public class User {

    /**
     * ID пользователя
     */

    private Long id;

    /**
     * Имя пользователя
     */
    private String userName;

    /**
     * Фамилия пользователя
     */
    private String lastName;

    /**
     * Электронная почта
     */
    private String email;

    /**
     * Пароль
     */
    private String password;

    /**
     * Возраст пользователя
     */
    private Integer age;

    /**
     * Роли пользователя
     */
    private Set<RoleEntity> roles = new HashSet<>();

    public User() {}

    public User(Long id, String userName, String lastName, String email, String password, Integer age, Set<RoleEntity> roles) {

        this.id = id;
        this.userName = userName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.age = age;
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Integer getAge() {
        return age;
    }

    public Set<RoleEntity> getRoles() {return roles;}

    public void setId(Long id) {this.id = id;}

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRoles(Set<RoleEntity> roles) {this.roles = roles;
    }

    public void setAge(Integer age) {
        this.age = age;
        if (age < 1) { throw new IllegalArgumentException ("Возраст должен быть больше 0");}
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id) && Objects.equals(userName, user.userName) && Objects.equals(lastName, user.lastName) && Objects.equals(email, user.email) && Objects.equals(password, user.password) && Objects.equals(age, user.age);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userName, lastName, email, password, age);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", age=" + age +
                '}';
    }
}
