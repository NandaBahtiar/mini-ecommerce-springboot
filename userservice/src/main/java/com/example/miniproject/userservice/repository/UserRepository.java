package com.example.miniproject.userservice.repository;
import com.example.miniproject.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}