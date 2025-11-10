package com.hex.task.config;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.hex.task.exception.InvalidIdException;
import com.hex.task.exception.UsernameAlreadyExist;


@ControllerAdvice
public class GlobalExceptionHandler {
    


    @ExceptionHandler(InvalidIdException.class)
    public ResponseEntity<?> handleInvalidIdException(InvalidIdException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

     @ExceptionHandler(UsernameAlreadyExist.class)
    public ResponseEntity<?> handleUsernameAlreadyExist(UsernameAlreadyExist e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
