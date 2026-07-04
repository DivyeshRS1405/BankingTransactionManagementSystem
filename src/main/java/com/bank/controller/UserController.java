package com.bank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bank.entity.User;
import com.bank.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    // ================= REGISTER USER =================
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    // ================= GET ALL USERS =================
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // ================= GET USER BY ID =================
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // ================= GET USER BY EMAIL =================
    @GetMapping("/email/{email}")
    public User getUserByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email);
    }

    // ================= UPDATE USER =================
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @RequestBody User user) {

        return userService.updateUser(id, user);
    }

    // ================= DELETE USER =================
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "User Deleted Successfully";
    }

    // ================= CHECK EMAIL =================
    @GetMapping("/check-email/{email}")
    public boolean checkEmail(@PathVariable String email) {

        return userService.existsByEmail(email);
    }

    // ================= CHECK MOBILE =================
    @GetMapping("/check-mobile/{mobile}")
    public boolean checkMobile(@PathVariable String mobile) {

        return userService.existsByMobileNumber(mobile);
    }

}