package com.rothurtech.restdemo.exception;

public class UserAgeInvalidException extends RuntimeException{
    public UserAgeInvalidException(Integer age){
        super("Invalid user age: " + age);
    }
}
