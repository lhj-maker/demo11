package com.myself.demo1.Repository;


import com.myself.demo1.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // 根据用户名查用户
    Optional<User> findByUsername(String username);
}
