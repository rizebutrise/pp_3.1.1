package com.example31._springboot.services;



import com.example31._springboot.dao.UserDao;
import com.example31._springboot.models.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }
    @Override
    public User getUserById(long id) {
        return userDao.getUserById(id);
    }

    @Override
    public void saveNewUser(User user) {
        userDao.saveNewUser(user);
    }

    @Override
    public void updateUser(User userUpdate) {
        userDao.updateUser(userUpdate);
    }

    @Override
    public void deleteUserById(long id) {
        userDao.deleteUserById(id);
    }
}
