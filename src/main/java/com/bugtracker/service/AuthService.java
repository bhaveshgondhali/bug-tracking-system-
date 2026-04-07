package com.bugtracker.service;

import com.bugtracker.dao.UserDAO;
import com.bugtracker.entity.User;

public class AuthService {

    private UserDAO userDAO = new UserDAO();

    public User login(String username, String password) {
        return userDAO.login(username, password);
    }
}