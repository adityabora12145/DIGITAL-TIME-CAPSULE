package com.timecapsule.service;

import com.timecapsule.dao.UserDAO;
import com.timecapsule.model.User;
import com.timecapsule.security.PasswordUtils;

public class AuthService {

    public static boolean register(String username, String password) {

        String hash = PasswordUtils.hashPassword(password);
        return UserDAO.register(username, hash);
    }

    public static User login(String username, String password) {

        User user = UserDAO.getUserByUsername(username);

        if(user == null) return null;

        if(PasswordUtils.verifyPassword(password, user.getPasswordHash())){
            return user;
        }

        return null;
    }
}