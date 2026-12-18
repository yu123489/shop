package com.shop.service.impl;

import com.shop.dao.UserMapper;
import com.shop.entity.User;
import com.shop.service.UserService;
import com.shop.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

public class UserServiceImpl implements UserService {
    @Override
    public User login(String username, String password) {
        // 参数为空直接返回，避免空指针
        if (username == null || password == null) {
            return null;
        }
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

    @Override
    public String register(User user) {
        if (user == null || user.getUsername() == null || user.getPassword() == null) {
            return "用户名和密码不能为空";
        }
        String username = user.getUsername().trim();
        if (username.isEmpty()) {
            return "用户名不能为空";
        }

        SqlSession session = null;
        try {
            session = MyBatisUtil.getSqlSession();
            UserMapper mapper = session.getMapper(UserMapper.class);

            // 1) 查重：用户名唯一
            if (mapper.selectByUsername(username) != null) {
                return "用户名已存在，请换一个";
            }

            // 2) 插入：角色强制为 user，防止有人伪造 role 提权
            user.setUsername(username);
            user.setRole("user");
            int rows = mapper.insert(user);
            return rows > 0 ? null : "注册失败，请稍后重试";
        } finally {
            if (session != null) session.close();
        }
    }

}



