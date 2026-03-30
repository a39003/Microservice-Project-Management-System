package com.vti.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vti.entity.User;

public interface IUserRepository extends JpaRepository<User, Short> {
    User findByUsername(String username);


    boolean existsByUsername(String username);
}
