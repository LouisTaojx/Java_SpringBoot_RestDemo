package com.rothurtech.restdemo.service;

import com.rothurtech.restdemo.entity.User;
import com.rothurtech.restdemo.repository.UserRepositoy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepositoy userRepositoy;

    @Autowired
    public UserService (UserRepositoy userRepositoy){
        this.userRepositoy = userRepositoy;
    }

    public User createUser(User newU) {
        return userRepositoy.save(newU);
    }

    public User getById(Long id) {
        return userRepositoy.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found" + id));
    }

    public List<User> getAllUsers() {
        return userRepositoy.findAll();
    }


    public User updateUser(Long id, User newU) {
        User cur = getById(id);
        cur.setName(newU.getName());
        cur.setAge(newU.getAge());
        cur.setSalary(newU.getSalary());
        return userRepositoy.save(cur);
    }

    public void deleteUserById(Long userId) {

        if(!userRepositoy.existsById(userId)) throw new RuntimeException("No Such User exists" + userId);
        userRepositoy.deleteById(userId);
    }
}
