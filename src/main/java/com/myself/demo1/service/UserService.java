package com.myself.demo1.service;


import com.myself.demo1.entity.User;

public interface UserService {
    boolean register(String username, String password);
    User login(String username, String password);
}
