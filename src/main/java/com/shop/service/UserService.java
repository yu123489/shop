package com.shop.service;

import com.shop.entity.User;

public interface UserService {
    User login(String username, String password);
}

