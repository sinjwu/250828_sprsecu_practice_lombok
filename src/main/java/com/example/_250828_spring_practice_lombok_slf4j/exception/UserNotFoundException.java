package com.example._250828_spring_practice_lombok_slf4j.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String message) {
        super(message);
    }
}
