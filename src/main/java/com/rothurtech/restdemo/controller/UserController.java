package com.rothurtech.restdemo.controller;

import com.rothurtech.restdemo.entity.User;
import com.rothurtech.restdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/test")
    public String test(){
        return "this is a test";
    }

    @PostMapping
    public User create(@RequestBody User newU){
        return userService.createUser(newU);
    }

    @GetMapping("/{id}")
    public User getUserByID(@PathVariable Long id){
        return userService.getById(id);
    }

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User newU){
        return userService.updateUser(id, newU);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        userService.deleteUserById(id);
    }

}
