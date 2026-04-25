package com.anish.healthcare.repository;

import com.anish.healthcare.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}