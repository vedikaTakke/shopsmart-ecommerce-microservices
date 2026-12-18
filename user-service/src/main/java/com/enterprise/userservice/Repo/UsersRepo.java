package com.enterprise.userservice.Repo;

import com.enterprise.userservice.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepo extends JpaRepository<Users ,Long> {
    Users findByName(String name);
    Users findByEmail(String email);
}
