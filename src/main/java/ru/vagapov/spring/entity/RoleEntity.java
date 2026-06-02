package ru.vagapov.spring.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

import javax.persistence.*;

/**
 Класс-сущность Role Entity для таблицы БД*/
@Setter
@Getter
@Entity
@Table(name = "roles")
public class RoleEntity implements GrantedAuthority {
    public RoleEntity (){};

    @Id
    private Long id;

    @Column
    private String role;


    @Override
    public String getAuthority() {
        return role;
    }
}
