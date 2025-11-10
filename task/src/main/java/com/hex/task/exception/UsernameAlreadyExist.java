package com.hex.task.exception;

public class UsernameAlreadyExist extends  RuntimeException{
     public UsernameAlreadyExist(String message) {
        super(message);
    }
}
