package com.example31._springboot.dao;



import com.example31._springboot.models.User;

import java.util.List;

public interface UserDao {
    List<User> getAllUsers();

    User getUserById(long id);

    void saveNewUser(User user);

    void updateUser(User userUpdate);

    void deleteUserById(long id);
}
