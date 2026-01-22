package com.myself.demo1.service.impl;


import com.myself.demo1.Repository.UserRepository;
import com.myself.demo1.entity.User;
import com.myself.demo1.service.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean register(String username, String password) {
        // 判断用户是否存在
        Optional<User> existing = userRepository.findByUsername(username);
        if (existing.isPresent()) {
            return false; // 用户已存在
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setCreateTime(LocalDateTime.now());

        userRepository.save(user);
        return true;
    }

    @Override
    public User login(String username, String password) {
        Optional<User> optionalUser = userRepository.findByUsername(username);
        if (optionalUser.isEmpty()) {
            return null;
        }

        User user = optionalUser.get();
        if (!user.getPassword().equals(password)) {
            return null;
        }

        return user;
    }
}
