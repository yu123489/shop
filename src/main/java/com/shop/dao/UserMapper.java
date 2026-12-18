package com.shop.dao;


import com.shop.entity.User;

public interface UserMapper {
    // 根据用户名查询用户（登录用）
    User selectByUsername(String username);
}
