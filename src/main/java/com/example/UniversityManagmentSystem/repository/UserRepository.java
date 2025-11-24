package com.example.UniversityManagmentSystem.repository;

import com.example.UniversityManagmentSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}