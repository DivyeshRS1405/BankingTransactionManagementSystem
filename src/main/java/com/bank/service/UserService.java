package com.bank.service;

import java.util.List;

import com.bank.entity.User;

public interface UserService {

    // Register New User
    User saveUser(User user);

    // Get All Users
    List<User> getAllUsers();

    // Get User By Id
    User getUserById(Long id);

    // Update User
    User updateUser(Long id, User user);

    // Delete User
    void deleteUser(Long id);

    // Find User By Email
    User getUserByEmail(String email);

    // Check Email Exists
    boolean existsByEmail(String email);

    // Check Mobile Number Exists
    boolean existsByMobileNumber(String mobileNumber);

}