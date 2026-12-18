package com.shop.service;

import com.shop.entity.User;

public interface UserService {
    User login(String username, String password);
    /** 注册：成功返回 null，失败返回错误提示文字 */
    String register(User user);
}

