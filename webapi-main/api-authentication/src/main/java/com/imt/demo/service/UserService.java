package com.imt.demo.service;

import com.imt.demo.dao.UserDao;
import com.imt.demo.model.Token;
import com.imt.demo.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User findUserByNameAndPassword(String name, String password) {
        return userDao.findByNameAndPassword(name, password);
    }

    public User saveUser(User user) {
        return userDao.save(user);
    }

    public User findByName(String name) {
        return userDao.findByName(name);
    }
}
