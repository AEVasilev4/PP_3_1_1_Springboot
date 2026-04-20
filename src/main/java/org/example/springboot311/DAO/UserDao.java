package org.example.springboot311.DAO;

import org.example.springboot311.model.User;

import java.util.List;


public interface UserDao {
    List<User> getAllUsers();
    void saveUser(User user);
    User getUserById(long id);
    void updateUser(long id, User updatedUser);
    void deleteUser(User user);
}
