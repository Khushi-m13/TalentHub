package com.talenthub.service;

import com.talenthub.dao.UserDAO;
import com.talenthub.entity.User;

import java.util.List;

public class UserService {

    private UserDAO userDAO = new UserDAO();

    // Register User
    public boolean registerUser(User user) {
        return userDAO.registerUser(user);
    }

    // Login User
    public User loginUser(String email, String password) {
        return userDAO.loginUser(email, password);
    }

    // Get User By ID
    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }

    // Get All Users
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    // Update User
    public boolean updateUser(User user) {
        return userDAO.updateUser(user);
    }

    // Delete User
    public boolean deleteUser(int id) {
        return userDAO.deleteUser(id);
    }

}