package com.example.User.repository;

import com.example.User.entity.Passport;
import com.example.User.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {}


