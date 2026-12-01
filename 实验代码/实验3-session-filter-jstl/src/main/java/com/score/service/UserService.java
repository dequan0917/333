package com.score.service;

import com.score.dao.UserDao;
import com.score.model.User;

public class UserService {

    private final UserDao dao = new UserDao();

    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return null;
        }
        return dao.findByUsernameAndPassword(username.trim(), password);
    }
}
