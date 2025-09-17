package com.shreyashproject.GarageJobsSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shreyashproject.GarageJobsSystem.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}