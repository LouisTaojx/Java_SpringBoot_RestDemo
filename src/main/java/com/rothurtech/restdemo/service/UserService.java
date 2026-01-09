package com.rothurtech.restdemo.service;

import com.rothurtech.restdemo.entity.User;
import com.rothurtech.restdemo.exception.UserAgeInvalidException;
import com.rothurtech.restdemo.exception.UserNotFoundException;
import com.rothurtech.restdemo.repository.UserRepositoy;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepositoy userRepositoy;

    @Autowired
    public UserService (UserRepositoy userRepositoy){
        this.userRepositoy = userRepositoy;
    }

    @Transactional
    public User createUser(User newU) {
        validAge(newU.getAge());
        return userRepositoy.save(newU);
    }

    public User getById(Long id) {
        return userRepositoy.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public List<User> getAllUsers(String sortBy){
        if (sortBy == null || sortBy.isBlank()) {
            return userRepositoy.findAll();   // default DB order
        }

        if (!sortBy.equalsIgnoreCase("salary") && !sortBy.equalsIgnoreCase("age") && !sortBy.equalsIgnoreCase("name")) {
            sortBy = "salary";   // default
        }

        return userRepositoy.findAll(Sort.by(Sort.Direction.ASC, sortBy));
    }

    @Transactional
    public User updateUser(Long id, User newU) {
        validAge(newU.getAge());

        User cur = getById(id);
        cur.setName(newU.getName());
        cur.setAge(newU.getAge());
        cur.setSalary(newU.getSalary());
        return userRepositoy.save(cur);
    }

    public void deleteUserById(Long userId) {

        if(!userRepositoy.existsById(userId)) throw new UserNotFoundException(userId);
        userRepositoy.deleteById(userId);
    }

    private void validAge(Integer age){
        if (age == null || age < 0 || age > 150){
            throw new UserAgeInvalidException(age);
        }
    }
}
