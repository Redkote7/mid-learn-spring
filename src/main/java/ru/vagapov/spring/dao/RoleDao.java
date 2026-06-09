package ru.vagapov.spring.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.vagapov.spring.entity.RoleEntity;

public interface RoleDao extends JpaRepository <RoleEntity, Long> {
}
