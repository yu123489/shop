package com.shop.service.impl;

import com.shop.dao.UserMapper;
import com.shop.entity.User;
import com.shop.service.UserService;
import com.shop.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

public class UserServiceImpl implements UserService {
    @Override
    public User login(String username, String password) {
        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            User user = session.getMapper(UserMapper.class).selectByUsername(username);
            if (user != null && password.equals(user.getPassword())) {
                return user;
            }
            return null;
        } finally {
            if (session != null) session.close();
        }
    }
}
